package com.example.library.service;

import com.example.library.entity.Client;
import com.example.library.repository.ClientRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClientService {
    private final ClientRepository repo;
    public ClientService(ClientRepository repo) { this.repo = repo; }

    public List<Client> findAll() { return repo.findAll(); }
    public Client save(Client client) { return repo.save(client); }
    public void delete(Long id) { repo.deleteById(id); }
    public Client findById(Long id) { return repo.findById(id).orElse(null); }
}