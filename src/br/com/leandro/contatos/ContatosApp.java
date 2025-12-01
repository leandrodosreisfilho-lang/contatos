package br.com.leandro.contatos;

import br.com.leandro.contatos.model.Contato;
import br.com.leandro.contatos.repository.ContatoRepository;

import java.util.Scanner;

public class ContatosApp {
    public static void main(String[] args) {
        System.out.println("ALO");

        Scanner sc = new Scanner(System.in);

        //adicionando dados dos contatos
        Contato c1 = new Contato();

//        System.out.println("Digite o nome do contato: ");
//        c1.nome = sc.nextLine();
//        System.out.println("Digite o e-mail do contato: ");
//        c1.email= sc.nextLine();
//        System.out.println("Digite o telefone do contato: ");
//        c1.telefone = sc.nextLine();


        //ensinando ele a gravar
        ContatoRepository cr = new ContatoRepository();
//        cr.contato = c1;
//        cr.gravar();



    }

}
