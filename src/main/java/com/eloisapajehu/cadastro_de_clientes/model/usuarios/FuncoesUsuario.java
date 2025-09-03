package com.eloisapajehu.cadastro_de_clientes.model.usuarios;

public enum FuncoesUsuario
{
    ADMIN("ADMIN"),
    USER("USER");

    private String funcao;

    FuncoesUsuario(String funcao)
    {
        this.funcao = funcao;
    }
}
