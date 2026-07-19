// PARTE 2
//  * 1 Ler o nome e o sexo da pessoa separado por traco (-)
//  *  Exemplo:
//  *    "Larri - M", "Luana - F"
//  * 2 Guardar em listas separadas por sexo
//  * 3 Imprimir resposta no console com grupos separados
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Collections;

public class Parte2 {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      List<String> listaHomens = new ArrayList<>();
      List<String> listaMulheres = new ArrayList<>();

      System.out.println("Digite o nome e o sexo da pessoa separado por traco (-)\n Exemplo: Larri - M, Luana - F");
      String leitor = scanner.nextLine();

      for(String pessoa: leitor.split(",")){
        String[] partes = pessoa.split("-");
        String nome = partes[0].trim();
        String sexo = partes[1].trim();

        if(sexo.equals("M")){
          listaHomens.add(nome);

        }
        else if(sexo.equals("F")){
          listaMulheres.add(nome);
        }
      }

      System.out.println("Lista de homem: " + listaHomens);
      System.out.println("Lista de mulher: " + listaMulheres);

    }
}
