package Abstraction.Question_4.src.service;

public class DocumentService {
  private final FileStorageService storage;

  public DocumentService(FileStorageService storage) {
    if (storage == null) {
      throw new IllegalArgumentException("Storage provider must not be null");
    }
    this.storage = storage;
  }

  public void upload(String fileName, byte[] content) {
    storage.upload(fileName, content);
  }

  public byte[] download(String fileName) {
    return storage.download(fileName);
  }

  public void delete(String fileName) {
    storage.delete(fileName);
  }

  public boolean exists(String fileName) {
    return storage.exists(fileName);
  }
}
