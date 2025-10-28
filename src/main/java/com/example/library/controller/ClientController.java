package com.example.library.controller;

import com.example.library.entity.Client;
import com.example.library.service.ClientService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {
    private final ClientService service;
    public ClientController(ClientService service) { this.service = service; }

    @GetMapping
    public List<Client> getAll() { return service.findAll(); }

    @PostMapping
    public Client add(@RequestBody Client client) { return service.save(client); }

    @PutMapping("/{id}")
    public Client update(@PathVariable Long id, @RequestBody Client client) {
        Client existing = service.findById(id);
        if (existing == null) return null;
        existing.setFullName(client.getFullName());
        existing.setBirthDate(client.getBirthDate());
        return service.save(existing);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
