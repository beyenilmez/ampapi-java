package com.bedirhanyenilmez.ampapi.types;

import java.util.List;

/**
 * A page of records with pagination metadata
 *
 * @param TotalCount Total number of matching records
 * @param PageIndex Zero-based page index
 * @param PageSize Maximum number of records per page
 * @param TotalPages Total number of pages
 * @param HasNextPage Whether a next page exists
 * @param HasPreviousPage Whether a previous page exists
 * @param Records Records on the current page
 * @param <T> Type of the result
 */
public record PagedRecords<T>(
    Integer TotalCount,
    Integer PageIndex,
    Integer PageSize,
    Integer TotalPages,
    Boolean HasNextPage,
    Boolean HasPreviousPage,
    List<T> Records) {}
