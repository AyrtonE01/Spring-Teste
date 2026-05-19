package com.bn.springTeste.servicies;

import com.bn.springTeste.respositories.ClienteRepository;
import org.springframework.stereotype.Service;

@Service
public class SpringService {

    private final ClienteRepository repository;

    public SpringService(ClienteRepository repository, ClienteRepository repository1) {
        this.repository = repository1;
    }


}
