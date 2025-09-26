package com.todoList.Exceptions;

import java.util.NoSuchElementException;

public class TaskEmptyItem extends NoSuchElementException {
    public TaskEmptyItem(String message) {
        super(message);
    }
}
