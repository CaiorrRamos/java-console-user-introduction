import java.util.Scanner;

public class JavaConsoleUserIntroduction { 

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Olá! Vamos nos conhecer melhor! ");
        System.out.print("Informe seu nome: ");
        String name = scanner.nextLine();

        
        System.out.println("Informe sua idade: ");
        int age = scanner.nextInt();


        System.out.println();
        System.out.printf("Olá %s sua idade é %s \n", name, age);

        scanner.close();
    }
}