import java.util.Scanner;

public class Exemplo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1, s2;
        int x;

        System.out.println("Palavra ---> ");
        s1 = sc.next();

        sc.nextLine();
        System.out.println("Frase ---> ");
        s2 = sc.nextLine();

        System.out.println("Valor ---> ");
        x = sc.nextInt();

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(x);
    }
}
