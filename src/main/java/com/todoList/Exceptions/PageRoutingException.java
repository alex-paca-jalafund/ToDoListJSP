package com.todoList.Exceptions;

import java.io.IOException;

public class PageRoutingException extends IOException {
    public PageRoutingException(String message) {
        super(message);
    }
}
