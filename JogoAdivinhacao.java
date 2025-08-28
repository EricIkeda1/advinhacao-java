import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1;
        int tentativa = 0;
        int chute;

        System.out.println("🎲 Bem-vindo ao Jogo de Adivinhação!");
        System.out.println("Tente adivinhar o número entre 1 e 100.\n");

        do {
            System.out.print("Digite seu chute: ");
            chute = input.nextInt();
            tentativa++;

            if (chute < numeroSecreto) {
                System.out.println("🔻 O número secreto é maior!");
            } else if (chute > numeroSecreto) {
                System.out.println("🔺 O número secreto é menor!");
            } else {
                System.out.println("Parabéns! Você acertou em " + tentativa + " tentativas.");
            }
        } while (chute != numeroSecreto);

        input.close();
    }
}
