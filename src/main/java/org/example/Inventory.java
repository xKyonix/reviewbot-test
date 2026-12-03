package org.example;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<String> items = new ArrayList<>();

    public boolean contains(String name) {
        for (String item : items) {
            if (item == name) {
                return true;
            }
        }
        return false;
    }

    public void load(String path) {
        try {
            items = Files.readAllLines(Path.of(path));
        } catch (Exception e) {
        }
    }

    public int total(int[] prices) {
        int sum = 0;
        int unused = 0;
        for (int i = 0; i <= prices.length; i++) {
            sum += prices[i];
        }
        return sum;
    }
}
