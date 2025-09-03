package com.eloisapajehu.cadastro_de_clientes.controller;

import com.eloisapajehu.cadastro_de_clientes.infrastructure.repository.UsuarioRepository;
import com.eloisapajehu.cadastro_de_clientes.infrastructure.security.TokenService;
import com.eloisapajehu.cadastro_de_clientes.model.usuarios.AuthenticationDTO;
import com.eloisapajehu.cadastro_de_clientes.model.usuarios.CadastroDTO;
import com.eloisapajehu.cadastro_de_clientes.model.usuarios.LoginResponseDTO;
import com.eloisapajehu.cadastro_de_clientes.model.usuarios.Usuario;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name="autenticacao", description="Controlador para cadastrar e realizar login de usuários." )
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    TokenService tokenService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Operation(
            summary = "Realiza o login do usuário",
            description = "Autentica o usuário com nome de usuário e senha. Se válido, retorna um token JWT para acesso às rotas protegidas."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login realizado com sucesso. Retorna o token JWT.",
                    content = @Content(schema = @Schema(implementation = LoginResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Credenciais inválidas ou formato incorreto da requisição."),
            @ApiResponse(responseCode = "403", description = "Usuário não autorizado.")
    })
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados de autenticação: nome de usuário e senha",
                    required = true,
                    content = @Content(schema = @Schema(implementation = AuthenticationDTO.class))
            )
            @Valid @RequestBody AuthenticationDTO data
    ) {
        var usuarioSenha = new UsernamePasswordAuthenticationToken(data.nomeDeUsuario(), data.senha());
        var auth = this.authenticationManager.authenticate(usuarioSenha);
        var token = tokenService.geraToken((Usuario) auth.getPrincipal());

        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    @Operation(
            summary = "Cadastra um novo usuário",
            description = "Cria um novo usuário no sistema com nome de usuário, senha e função (ROLE)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário cadastrado com sucesso."),
            @ApiResponse(responseCode = "400", description = "Usuário já existente ou dados inválidos.")
    })
    @PostMapping("/cadastro")
    public ResponseEntity<Void> cadastro(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados para criação de um novo usuário",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CadastroDTO.class))
            )
            @Valid @RequestBody CadastroDTO user
    ) {
        if(this.usuarioRepository.findByNomeDeUsuario(user.nomeDeUsuario()) != null){
            return ResponseEntity.badRequest().build();
        }

        String senhaCriptografada = passwordEncoder.encode(user.senha());
        Usuario novoUsuario = new Usuario(user.nomeDeUsuario(), senhaCriptografada, user.funcao());

        this.usuarioRepository.save(novoUsuario);
        return ResponseEntity.ok().build();
    }
}
