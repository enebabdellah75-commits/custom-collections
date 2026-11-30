
package com.pluralsight.collection;

import java.util.ArrayList;
import java.util.List;

public class FixedList<T> {

    private int maxSize;
    private List<T> items = new ArrayList<>();

    public FixedList(int maxSize) {
        this.maxSize = maxSize;
    }

    public void add(T item) {
        if (items.size() >= maxSize) {
            throw new IllegalStateException("List is full!");
        }

        items.add(item);
    }

    public List<T> getItems() {
        return items;
    }
}
