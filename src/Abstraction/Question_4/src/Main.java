package Abstraction.Question_4.src;

import Abstraction.Question_4.src.impl.AzureStorage;
import Abstraction.Question_4.src.impl.GCPStorage;
import Abstraction.Question_4.src.impl.LocalStorage;
import Abstraction.Question_4.src.impl.S3Storage;
import Abstraction.Question_4.src.service.DocumentService;
import Abstraction.Question_4.src.service.FileStorageService;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class Main {
  public static void main(String[] args) {
    run("upload a valid file", Main::uploadValidFile);
    run("download a stored file", Main::downloadStoredFile);
    run("delete an existing file", Main::deleteExistingFile);
    run("check whether a file exists", Main::checkFileExists);
    run("reject a duplicate without replacing the file", Main::rejectDuplicate);
    run("reject null or empty content", Main::rejectInvalidContent);
    run("enforce each provider's file-size limit", Main::enforceSizeLimits);
    run("reject downloading a nonexistent file", Main::rejectMissingDownload);
    run("reject deleting a nonexistent file", Main::rejectMissingDelete);
    run("copy content on upload", Main::copyUploadedContent);
    run("copy content on download", Main::copyDownloadedContent);
    run("keep provider and instance storage separate", Main::keepStorageSeparate);
    run("add Azure without changing DocumentService", Main::useAzureStorage);
    System.out.println("All 13 test scenarios passed.");
  }

  private static void uploadValidFile() {
    DocumentService documents = new DocumentService(new LocalStorage());
    documents.upload("notes.txt", new byte[] {1, 2, 3});
    check(documents.exists("notes.txt"), "Uploaded file should exist");
  }

  private static void downloadStoredFile() {
    DocumentService documents = new DocumentService(new LocalStorage());
    byte[] expected = {1, 2, 3};
    documents.upload("notes.txt", expected);
    check(Arrays.equals(expected, documents.download("notes.txt")),
        "Downloaded bytes should match uploaded bytes");
  }

  private static void deleteExistingFile() {
    DocumentService documents = new DocumentService(new LocalStorage());
    documents.upload("notes.txt", new byte[] {1});
    documents.delete("notes.txt");
    check(!documents.exists("notes.txt"), "Deleted file should not exist");
  }

  private static void checkFileExists() {
    DocumentService documents = new DocumentService(new LocalStorage());
    check(!documents.exists("notes.txt"), "Missing file should not exist");
    documents.upload("notes.txt", new byte[] {1});
    check(documents.exists("notes.txt"), "Uploaded file should exist");
  }

  private static void rejectDuplicate() {
    DocumentService documents = new DocumentService(new LocalStorage());
    documents.upload("notes.txt", new byte[] {1});
    expectThrows(IllegalStateException.class,
        () -> documents.upload("notes.txt", new byte[] {2}));
    check(documents.download("notes.txt")[0] == 1, "Duplicate upload must not replace data");
  }

  private static void rejectInvalidContent() {
    DocumentService documents = new DocumentService(new LocalStorage());
    expectThrows(IllegalArgumentException.class, () -> documents.upload("null.bin", null));
    expectThrows(IllegalArgumentException.class, () -> documents.upload("empty.bin", new byte[0]));
    expectThrows(IllegalArgumentException.class, () -> documents.upload(" ", new byte[] {1}));
    check(!documents.exists("null.bin"), "Invalid upload must not store data");
    check(!documents.exists("empty.bin"), "Invalid upload must not store data");
  }

  private static void enforceSizeLimits() {
    expectTooLarge(new LocalStorage(), 5);
    expectTooLarge(new S3Storage(), 20);
    expectTooLarge(new GCPStorage(), 10);
  }

  private static void expectTooLarge(FileStorageService storage, int maxSizeInMb) {
    DocumentService documents = new DocumentService(storage);
    byte[] content = new byte[maxSizeInMb * 1024 * 1024 + 1];
    expectThrows(IllegalArgumentException.class, () -> documents.upload("large.bin", content));
    check(!documents.exists("large.bin"), "Oversized upload must not store data");
  }

  private static void rejectMissingDownload() {
    DocumentService documents = new DocumentService(new LocalStorage());
    expectThrows(NoSuchElementException.class, () -> documents.download("missing.txt"));
  }

  private static void rejectMissingDelete() {
    DocumentService documents = new DocumentService(new LocalStorage());
    expectThrows(NoSuchElementException.class, () -> documents.delete("missing.txt"));
  }

  private static void copyUploadedContent() {
    DocumentService documents = new DocumentService(new LocalStorage());
    byte[] content = {1};
    documents.upload("notes.txt", content);
    content[0] = 2;
    check(documents.download("notes.txt")[0] == 1,
        "Changing source array must not change stored data");
  }

  private static void copyDownloadedContent() {
    DocumentService documents = new DocumentService(new LocalStorage());
    documents.upload("notes.txt", new byte[] {1});
    byte[] downloaded = documents.download("notes.txt");
    downloaded[0] = 2;
    check(documents.download("notes.txt")[0] == 1,
        "Changing returned array must not change stored data");
  }

  private static void keepStorageSeparate() {
    DocumentService firstS3 = new DocumentService(new S3Storage());
    DocumentService secondS3 = new DocumentService(new S3Storage());
    DocumentService local = new DocumentService(new LocalStorage());

    firstS3.upload("same-name.txt", new byte[] {1});
    secondS3.upload("same-name.txt", new byte[] {2});
    local.upload("same-name.txt", new byte[] {3});

    check(firstS3.download("same-name.txt")[0] == 1,
        "First S3 instance should keep its own data");
    check(secondS3.download("same-name.txt")[0] == 2,
        "Second S3 instance should keep its own data");
    check(local.download("same-name.txt")[0] == 3,
        "Local storage should keep its own data");
  }

  private static void useAzureStorage() {
    DocumentService documents = new DocumentService(new AzureStorage());
    documents.upload("azure.txt", new byte[] {1});
    check(documents.download("azure.txt")[0] == 1,
        "DocumentService should work with AzureStorage");
  }

  private static void run(String name, Runnable test) {
    test.run();
    System.out.println("PASS: " + name);
  }

  private static void expectThrows(
      Class<? extends RuntimeException> expected, Runnable action) {
    try {
      action.run();
    } catch (RuntimeException actual) {
      if (expected.isInstance(actual)) {
        return;
      }
      throw new AssertionError(
          "Expected " + expected.getSimpleName() + " but got " + actual, actual);
    }
    throw new AssertionError("Expected " + expected.getSimpleName() + " to be thrown");
  }

  private static void check(boolean condition, String message) {
    if (!condition) {
      throw new AssertionError(message);
    }
  }
}
