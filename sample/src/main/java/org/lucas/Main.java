package org.lucas;

import org.lucas.model.PersonBuilder;

public class Main {
    public static void main(String[] args) {
        var person = new PersonBuilder()
                .id(1)
                .name("John")
                .build();

        System.out.println(person);
    }
}
