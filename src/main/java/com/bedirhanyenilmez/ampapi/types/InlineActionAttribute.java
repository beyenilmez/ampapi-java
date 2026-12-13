package com.bedirhanyenilmez.ampapi.types;

/**
 * An inline action object
 *
 * @param Argument The argument
 * @param Caption The caption
 * @param IsClientSide Whether the action is client-side
 * @param Method The method
 * @param Module The module
 */
public record InlineActionAttribute(
    String Argument, String Caption, Boolean IsClientSide, String Method, String Module) {}
