import java.util.Scanner;


public class Contador {
   public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Digite o número inicial: ");
    int numero1 = scanner.nextInt();
    System.out.print("Digite o número final: ");
    int numero2 = scanner.nextInt();
    Boolean contagem = numero1 > numero2;
    
    try {
        Contar.contar(numero1, numero2);
    } catch (ParametrosInvalidosException e) {
        System.out.println("Erro: " + e.getMessage());
    } finally {
        if (contagem == false){
            System.out.println("Contagem finalizada.");
        }scanner.close();
    }

     



   }


   }



