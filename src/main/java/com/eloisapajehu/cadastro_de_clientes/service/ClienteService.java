package com.eloisapajehu.cadastro_de_clientes.service;

import com.eloisapajehu.cadastro_de_clientes.infrastructure.repository.ClienteRepository;
import com.eloisapajehu.cadastro_de_clientes.model.Cliente;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;

@Service
public class ClienteService
{
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository)
    {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listarClientes()
    {

        return clienteRepository.findAll();
    }

    public Optional<Cliente> buscarPorId(Integer id)
    {
        return clienteRepository.findById(id);
    }

    public Optional<Cliente> buscarPorNome(String nome)
    {
        return clienteRepository.findByNome(nome);
    }

    public Optional<Cliente> buscarPorEmail(String email)
    {
        return clienteRepository.findByEmail(email);
    }

    public Optional <Cliente> buscarPorCpf(String cpf)
    {
        return clienteRepository.findByCpf(cpf);
    }

    public  Cliente salvarCliente(Cliente cliente)
    {
        cliente.setIdade(cliente.calcularIdade(cliente.getDataNasc()));
        return clienteRepository.save(cliente);
    }

    public void deletarCliente(Integer id)
    {
        clienteRepository.deleteById(id);
    }

    public void editarCliente(Integer id, Cliente cliente)
    {
        Optional<Cliente> clienteAntigo = Optional.ofNullable(clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente nao encontrado")));
        Cliente novoCliente = Cliente.builder()
                .nome(cliente.getNome() !=  null ? cliente.getNome() : clienteAntigo.get().getNome())
                .cpf(cliente.getCpf()  !=  null ? cliente.getCpf() : clienteAntigo.get().getCpf())
                .email(cliente.getEmail()  !=  null ? cliente.getEmail() : clienteAntigo.get().getEmail())
                .dataNasc(cliente.getDataNasc() !=  null ? cliente.getDataNasc() : clienteAntigo.get().getDataNasc())
                .id(clienteAntigo.get().getId())
                .build();
            clienteRepository.save(novoCliente);
    }
}
