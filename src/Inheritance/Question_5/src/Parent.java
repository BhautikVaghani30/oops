package Inheritance.Question_5.src;

import java.io.IOException;

class Parent {
    public Number getValue() {
        return 100;
    }
}

class Child extends Parent {
    @Override
    public Integer getValue() {
        return 200;
    }
}