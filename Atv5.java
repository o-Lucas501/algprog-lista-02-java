import java.util.Scanner;

public class Atv5 {
    public static void main(String[] args) throws Exception {
       Scanner scanner = new Scanner(System.in);
       
        
         System.out.print("Informe o preço da viagem para a Alemanha: ");
        double precoAlemanha = scanner.nextDouble();

        System.out.print("Informe o preço da viagem para Portugal: ");
        double precoPortugal = scanner.nextDouble();

        System.out.print("Informe o preço da viagem para Itália: ");
        double precoItalia = scanner.nextDouble();

        System.out.print("Informe a quantidade de pessoas que irão na viagem: ");
        int pessoas = scanner.nextInt();

        // Cálculo do valor total
        double totalViagem = (precoAlemanha + precoPortugal + precoItalia) * pessoas;

        // Saída
        System.out.printf("O valor total da Eurotrip para cada pessoa é: "+totalViagem);

    }
}
