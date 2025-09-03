package com.eloisapajehu.cadastro_de_clientes.controller;

import com.eloisapajehu.cadastro_de_clientes.model.Cliente;
import com.eloisapajehu.cadastro_de_clientes.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name="clientes", description="Controlador para cadastrar, atualizar, deletar e visualizar dados de clientes." )
@RestController
@RequestMapping("/api/clientes")
public class ClienteController
{
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService)
    {
        this.clienteService = clienteService;
    }

    @Operation(
            summary = "Retorna uma lista de clientes cadastrados",
            description = "Busca todos os clientes cadastrados no sistema."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Clientes encontrados com sucesso."),
            @ApiResponse(responseCode = "404", description = "Clientes não encontrados."),
            @ApiResponse(responseCode = "403", description = "Usuário não autenticado ou sem permissão.")
    })
    @GetMapping
    public List<Cliente> buscarClientes() {
        return clienteService.listarClientes();
    }

    @Operation(
            summary = "Retorna as informações do cliente pelo ID",
            description = "Busca um cliente cadastrado no sistema a partir do seu ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado com sucesso."),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado."),
            @ApiResponse(responseCode = "403", description = "Usuário não autenticado ou sem permissão.")
    })
    @GetMapping("/id/{id}")
    public ResponseEntity<Cliente> buscarClientePorId(@PathVariable Integer id) {
        return clienteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Retorna as informações do cliente pelo nome",
            description = "Busca um cliente cadastrado no sistema a partir do seu nome."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado com sucesso."),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado."),
            @ApiResponse(responseCode = "403", description = "Usuário não autenticado ou sem permissão.")
    })
    @GetMapping("/nome/{nome}")
    public ResponseEntity<Cliente> buscarClientePorNome(@PathVariable String nome) {
        return clienteService.buscarPorNome(nome)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Inclui um novo cliente",
            description = "Cadastra um novo cliente no banco de dados."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cliente cadastrado com sucesso."),
            @ApiResponse(responseCode = "400", description = "Dados inválidos para cadastro."),
            @ApiResponse(responseCode = "403", description = "Usuário não autenticado ou sem permissão.")
    })
    @PostMapping
    public Cliente incluirCliente(@RequestBody Cliente cliente) {
        return clienteService.salvarCliente(cliente);
    }

    @Operation(
            summary = "Edita um cliente existente",
            description = "Atualiza as informações de um cliente já cadastrado."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente atualizado com sucesso."),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado."),
            @ApiResponse(responseCode = "400", description = "Dados inválidos para atualização."),
            @ApiResponse(responseCode = "403", description = "Usuário não autenticado ou sem permissão.")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> editarCliente(@RequestBody Cliente cliente, @PathVariable Integer id) {
        clienteService.editarCliente(id, cliente);
        return ResponseEntity.ok(cliente);
    }

    @Operation(
            summary = "Exclui um cliente existente",
            description = "Remove permanentemente um cliente do banco de dados."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cliente excluído com sucesso."),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado."),
            @ApiResponse(responseCode = "403", description = "Usuário não autenticado ou sem permissão.")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirCliente(@PathVariable Integer id) {
        clienteService.deletarCliente(id);
        return ResponseEntity.noContent().build();
    }
}
