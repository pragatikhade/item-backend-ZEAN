package com.example.demo;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ItemService {

    private final List<Item> items = new ArrayList<>();

    // create
    public Item addItem(Item item) {
        items.add(item);
        return item;
    }

    // get by id
    public Item getById(Long id) {

        for (Item item : items) {
            if (item.getId() != null && item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }

    // get all
    public List<Item> getAll() {
        return items;
    }
}
