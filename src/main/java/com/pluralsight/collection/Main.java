
package com.pluralsight.collection;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        FixedList<Integer> numbers = new FixedList<>(3);

        numbers.add(10);
        numbers.add(3);
        numbers.add(92);

        // This should fail because the list is full
        // numbers.add(43);

        System.out.println("Number of items: " + numbers.getItems().size());
        System.out.println(numbers.getItems());

        FixedList<LocalDate> dates = new FixedList<>(2);

        dates.add(LocalDate.now());
        dates.add(LocalDate.now());

        // This should fail because the list is full
        // dates.add(LocalDate.now());

        System.out.println("Date items: " + dates.getItems().size());
        System.out.println(dates.getItems());
    }
}
