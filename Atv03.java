import java.util.Scanner;

public class Atv03 {
    public static void main(String[] args) throws Exception {
        Scanner scanner =new Scanner(System.in);
        int nota1,nota2,nota3,nota4,conta;
        
        System.out.println("Primeira nota: ");
        nota1 = scanner.nextInt();

        System.out.println("Segunda nota: ");
        nota2 = scanner.nextInt();

        System.out.println("Terceira nota: ");
        nota3 = scanner.nextInt();

        System.out.println("Quarta nota: ");
        nota4 = scanner.nextInt();

        conta = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.println("Media: "+conta);
    }
}
