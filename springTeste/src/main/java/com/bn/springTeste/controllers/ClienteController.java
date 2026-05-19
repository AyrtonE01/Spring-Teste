package com.bn.springTeste.controllers;

import com.bn.springTeste.models.ClienteModel;
import com.bn.springTeste.models.ProdutoModel;
import com.bn.springTeste.respositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping
    public List<ProdutoModel> getAllClientes(){
        return clienteRepository.findAll();
    }

    @PostMapping
    public ClienteModel save(@RequestBody ClienteModel cliente){
        return clienteRepository.save(cliente);
    }
}
