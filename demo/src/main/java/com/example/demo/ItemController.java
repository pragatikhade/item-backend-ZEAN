package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "*")
//@CrossOrigin(origins = "http://localhost:5173")

public class ItemController {

    @Autowired
    private ItemService itemService;

    // create
    @PostMapping
    public ResponseEntity<Item> create(@RequestBody Item item) {
        return ResponseEntity.ok(itemService.addItem(item));
    }

    // get by id
    @GetMapping("/{id}")
    public ResponseEntity<Item> getById(@PathVariable Long id) {

        Item item = itemService.getById(id);

        if (item == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(item);
    }

    // get all
    @GetMapping
    public List<Item> getAll() {
        return itemService.getAll();
    }
}
