package com.bedirhanyenilmez.ampapi.types;

/**
 * A file included in a folder upload
 *
 * @param RelativePath Relative path of the file
 * @param Base64Data Base64-encoded file contents
 */
public record FolderUploadFile(String RelativePath, String Base64Data) {}
