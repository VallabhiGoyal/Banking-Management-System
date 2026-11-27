package com.vallabhi.bank.util;

import com.vallabhi.bank.exceptions.ValidationException;

@FunctionalInterface
public interface Validation<T> {
    void validate(T value) throws ValidationException;
}
