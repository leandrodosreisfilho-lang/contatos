package br.com.leandro.contatos.repository;

import br.com.leandro.contatos.model.Contato;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class ContatoRepository {

    public Contato contato; //poublico pq sera usado fora do ContatoRepository
    private Path arquivo = Paths.get("/Users/25203700/ds1t/contatos.csv"); //privado pois so sera utilizado aqui

    //forma de descobir erros na gravacao do arquivo csv
    public void gravar(){
         //onde gravamos
        try {
            Files.writeString(arquivo, contato.serializarContato(), StandardOpenOption.APPEND);//oque vamos gravar e onde Append indica final
            System.out.println("Contato " + contato.nome + " gravado com sucesso");
        } catch (IOException erro) {
            erro.printStackTrace(); //avisa caso de erro
        }
    }
    public void listarContatos(){
        try {
            List<String> contatos = Files.readAllLines(arquivo);

            int contador = 0;
            while (contador < contatos.size()) {
                String[] linhaContato = contatos.get(contador).split(";"); //split corta para diferenciar
                System.out.println("nome: " + linhaContato[1]);
                System.out.println("email: " + linhaContato[2]);
                System.out.println("telefone: " + linhaContato[3]);
                System.out.println("----------------------");
//                System.out.println(contatos.get(contador));
                contador++; //impede looping ao adicionar um a mais ao contador

            }

        } catch (IOException erro) {
            erro.printStackTrace();
        }
    }
}
