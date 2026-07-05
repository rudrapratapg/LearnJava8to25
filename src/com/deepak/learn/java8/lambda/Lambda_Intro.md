# Introduction

## What is Lambda?
  Lambda is equivalent to a function/method with a name
  Lambda are also referred to as anonymous functions.
  It has all the qualities that a normal method has:
    Parameters
    Body
    Return type
    
  Not ties to any class.
  Can also be passed as a variable/parameter
  Can also be assigned to a variable
  
## Syntax
    ( )              ->         {  }
    Input params    Arrow       Lambda body
    
    
## Usage
    Lambda is mainly used for implementing functional interfaces (SAM)
    SAM - Single Abstract Method
    
    @FunctionalInterface
    public interface Comparator<T> {
        int comparator(T o1, T o2);
    }
    
    @FunctionalInterface
    public interface Runnable<T> {
        public abstract void run();
    }