package jovemprogramadorajava;

import java.util.Scanner;

public class imput {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int idade;
        System.out.println("Olá,digite sua idade:");
        idade = scan.nextInt();
        System.out.println("Sua idade eh:" + idade);

    }
}
