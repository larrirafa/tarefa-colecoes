import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**@author Larri Rafael
 * PARTE 1
 * 1 ler nomes do console separados por virgula (,)
 * 2 Guardar em uma ArrayList lista
 * 3 Fazer a ordenacao dos dados em ordem alfabettica
 * 4 Imprimir no console
 *
 * PARTE 2
 * 1 Ler o nome e o sexo da pessoa separado por traco (-)
 *  Exemplo:
 *    "Larri - M", "Luana - F"
 * 2 Guardar em listas separadas por sexo
 * 3 Imprimir resposta no console com grupos separados
 */

public class Parte1 {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    List<String> nomes = new ArrayList();

    // Parte 1
    System.out.println("Digite os nomes separados por virgula: ");
    String leitor = scanner.nextLine();

    // Parte 2
    for(String nome: leitor.split(",")){
      nomes.add(nome.trim());
    }

    // Parte 3

    Collections.sort(nomes);

    // Parte 4
    System.out.println(nomes);

  }
}
