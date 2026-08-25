import java.util.Scanner;

public class aula1
{
    public static void main(String[] args) {
        Scanner Z = new Scanner(System.in);

        System.out.println("Digite o primeiro numero da soma:");
        double numero_2 = Z.nextDouble();

        System.out.println("Digite o segundo numero da soma:");
        double numero_1 = Z.nextDouble();

        System.out.println("Digite o terceiro numero da soma:");
        int numero_3 = Z.nextInt();

        double soma = numero_1 + numero_2 + numero_3;
        double media = soma / 2;

        if (media >= 6)
            System.out.println("Voce foi aprovado, sua media foi: " + media);
        else {
            System.out.println("Esta na recuperacao");
            System.out.println("Qual a nota do aluno na AVS?");
            int avs = Z.nextInt();
            double soma2 = numero_2 + numero_1 + avs;
            double media2 = soma2 / 2;

            if (media2 >= 6)
                System.out.println("Voce foi aprovado na AVS, sua media foi: " + media2);
            else
                System.out.println("Voce foi reprovado, sua media ficou: " + media2);
        }
        Z.close();
    }
}