package Abstraction.Question_4.src.impl;

import Abstraction.Question_4.src.service.FileStorageService;

public class GCPStorage extends FileStorageService {
  private static final long MAX_FILE_SIZE_IN_BYTES = 10L * 1024 * 1024;

  @Override
  protected long maximumFileSizeInBytes() {
    return MAX_FILE_SIZE_IN_BYTES;
  }
}
