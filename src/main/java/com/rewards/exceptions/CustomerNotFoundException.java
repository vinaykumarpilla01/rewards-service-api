package com.rewards.exceptions;

public class CustomerNotFoundException extends RuntimeException {
    /* * This class is used to represent the exception that will be thrown
     *  when a resource is not found. It extends RuntimeException
     *  which is an unchecked exception. It has a constructor that takes
     *  a message as a parameter and passes it to the superclass constructor. * /
     */
    public CustomerNotFoundException(String message) {
        super(message);
    }

}
