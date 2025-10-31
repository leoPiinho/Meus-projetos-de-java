import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escreva o primeiro nome:");
        String firstName = scanner.next();
        System.out.println("Escreva o ultimo nome");
        String secondName= scanner.next();

        Email email1 = new Email(firstName,secondName);
        email1.setCargo();
        email1.exibirFicha();

    }
}
