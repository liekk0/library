package com.library.libraryspringboot.error;

public class NotFoundException extends RuntimeException{
    public NotFoundException(String message) { super(message); }
}
