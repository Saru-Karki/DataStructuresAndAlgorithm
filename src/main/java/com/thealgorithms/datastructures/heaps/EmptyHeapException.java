package com.thealgorithms.datastructures.heaps;

/**
 * used on an empty heap.
 */
@SuppressWarnings("serial")
public class EmptyHeapException extends Exception {

    public EmptyHeapException(String message) {
        super(message);
    }

    public EmptyHeapException(String message, Throwable cause) {
        super(message, cause);
    }
}
