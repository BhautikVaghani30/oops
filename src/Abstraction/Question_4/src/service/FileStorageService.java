package Abstraction.Question_4.src.service;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public abstract class FileStorageService {
  private final Map<String, byte[]> storage = new HashMap<>();

  public final void upload(String fileName, byte[] content) {
    validateFileName(fileName);
    if (content == null || content.length == 0) {
      throw new IllegalArgumentException("File content must not be null or empty");
    }
    if (content.length > maximumFileSizeInBytes()) {
      throw new IllegalArgumentException("File exceeds this provider's maximum size");
    }
    if (storage.containsKey(fileName)) {
      throw new IllegalStateException("A file with this name already exists: " + fileName);
    }

    storage.put(fileName, content.clone());
  }

  public final byte[] download(String fileName) {
    validateFileName(fileName);
    byte[] content = storage.get(fileName);
    if (content == null) {
      throw new NoSuchElementException("File does not exist: " + fileName);
    }
    return content.clone();
  }

  public final void delete(String fileName) {
    validateFileName(fileName);
    if (!storage.containsKey(fileName)) {
      throw new NoSuchElementException("File does not exist: " + fileName);
    }
    storage.remove(fileName);
  }

  public final boolean exists(String fileName) {
    validateFileName(fileName);
    return storage.containsKey(fileName);
  }

  protected abstract long maximumFileSizeInBytes();

  private static void validateFileName(String fileName) {
    if (fileName == null || fileName.isBlank()) {
      throw new IllegalArgumentException("File name must not be null or blank");
    }
  }
}
