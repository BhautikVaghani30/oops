package Abstraction.Question_4.src.impl;

import Abstraction.Question_4.src.service.FileStorageService;

public class AzureStorage extends FileStorageService {
  @Override
  protected long maximumFileSizeInBytes() {
    return Long.MAX_VALUE;
  }
}
