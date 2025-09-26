package com.github.paintxd.crudprogic.exception;

public class DuplicatedEmailException extends RuntimeException {

    private static final String message = "Email already registered";

    public DuplicatedEmailException() {
        super(message);
    }
}
