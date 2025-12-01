package br.com.leandro.contatos.model;

import java.util.UUID;

public class Contato {
    public String nome;
    public String email;
    public String telefone;
    public String id = UUID.randomUUID().toString(); //cria id aleatorio

    public String serializarContato() {
        Contato contato = new Contato();
        String contatoSerializado = id + ";" + nome+ ";" + email + ";" + telefone + "\n"; //"\n serve para ir para proxima linha
        return contatoSerializado;
    }
}
