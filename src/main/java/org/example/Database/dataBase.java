package org.example.Database;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class dataBase {
    private static dataBase instance = new dataBase();

    private final Map<String, List<?>> tables = new HashMap<>();

    public static dataBase getInstance() {
        return instance;
    }

    private dataBase() {
    }

    public <T> List<T> getTable(String tableName) {
        return (List<T>) tables
                .computeIfAbsent(tableName, k -> new ArrayList<T>());
    }
}