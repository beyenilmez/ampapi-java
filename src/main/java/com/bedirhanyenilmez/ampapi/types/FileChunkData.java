package com.bedirhanyenilmez.ampapi.types;

/**
 * A chunk of file data
 *
 * @param Base64Data The base64 data
 * @param BytesLength The length of the data in bytes
 */
public record FileChunkData(String Base64Data, Integer BytesLength) {}
