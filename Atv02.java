import java.util.Scanner;

public class Atv02 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        int num,num2,soma,multi,menos;
        
        
        System.out.println("Informe o primeiro numero: ");
        num = scanner.nextInt();

        System.out.println("Informe o segundo: ");
        num2 = scanner.nextInt();
        

        soma = num + num2;
        menos = num - num2;
        multi = num * num2;
        System.out.println("\nA soma: "+soma+ "\nA subtração: "+menos+ "\nA multiplicação: "+multi);
        
    }
}
