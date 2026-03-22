import java.util.Scanner;

public class Atv04 {  
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int preco,litros,total; 
        
        System.out.print("Informe o preço do litro da gasolina: ");
         preco = scanner.nextInt();

        System.out.print("Informe a quantidade de litros vendidos: ");
         litros = scanner.nextInt();

        // Cálculo
        total = preco * litros;

        // Saída
        System.out.printf("O valor a ser pago é: "+ total);
        
    }
}
