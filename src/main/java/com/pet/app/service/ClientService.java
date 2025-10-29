package com.pet.app.service;

import com.pet.app.model.Client;
import com.pet.app.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Optional<Client> getById(Long id) {
        return clientRepository.findById(id);
    }

    public Client create(Client client) {
        client.setDateIngresion(LocalDate.now());
        return clientRepository.save(client);
    }

    public Client update(Long id, Client clientDetails) {
        Optional<Client> client = clientRepository.findById(id);
        if (client.isPresent()) {
            Client existingClient = client.get();
            return clientRepository.save(existingClient);
        }
        return null;
    }

    public void delete(Long id) {
        clientRepository.deleteById(id);
    }
}
