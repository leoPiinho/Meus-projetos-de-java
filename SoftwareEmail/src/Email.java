import java.util.Random;
import java.util.Scanner;



public class Email {

    Scanner leitura = new Scanner(System.in);

    private String first;
    private String second;
    private String cargo;

    public  Email(String first, String second) {
        this.first = first;
        this.second = second;
    }

    public String getCargo() {
        return cargo;
    }

    public String getSecond() {
        return second;
    }

    public String getFirst() {
        return first;
    }


    public void setCargo() {
        System.out.println("Qual o cargo do " + first + " " + second);
        System.out.println("1-estagiario\n 2-junior\n 3-pleno\n 4-senior");

        int escolha = leitura.nextInt();

        switch (escolha) {
            case 1:
                this.cargo = "Estagiario";
                break;
            case 2:
                this.cargo = "Junior";
                break;
            case 3:
                this.cargo = "Pleno";
                break;
            case 4:
                this.cargo = "Senior";
                break;
            default:
                this.cargo = "Opção inválida";
                break;
        }
    }

    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_+={}[]";

    public static String generate(int length) {
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int idx = rnd.nextInt(CHARS.length());
            sb.append(CHARS.charAt(idx));
        }
        return sb.toString();
    }


    public void exibirFicha() {
        System.out.println("Nome do usuario:" + getFirst() + " " + getSecond());
        System.out.println("Cargo:" + cargo);
        System.out.println("Email: " + getFirst() + getSecond() + "@gmail.com");
        System.out.println("Senha do usuario:" + generate(8));
    }



}


