package pedra;

import java.util.Random;
import java.util.Scanner;

public class pedrapapelaoutesoura {

    int escolhaDoUsuario;

    public void obterDados() {
        Scanner leitor = new Scanner(System.in);
        Random random = new Random();
        boolean continuar = true;

        System.out.println("======= JOKENPÔ =======");

        while (continuar) {
            System.out.println("Faça a sua escolha");
            System.out.println("1 - Pedra");
            System.out.println("2 - Papel");
            System.out.println("3 - Tesoura");
            System.out.print("Digite o número que condiz com a sua escolha: ");
            escolhaDoUsuario = leitor.nextInt();

            int computador = random.nextInt(3) + 1;


            System.out.println("Você escolheu: " + nomeJogada(escolhaDoUsuario));
            System.out.println("Computador escolheu: " + nomeJogada(computador));


            if (escolhaDoUsuario == computador) {
                System.out.println("Empate... na próxima você vai perder e feio ");
            } else if ((escolhaDoUsuario == 1 && computador == 3) ||
                    (escolhaDoUsuario == 2 && computador == 1) ||
                    (escolhaDoUsuario == 3 && computador == 2)) {
                System.out.println("Pera... você venceu???? Trapaceou né?");
            } else if (escolhaDoUsuario >= 1 && escolhaDoUsuario <= 3) {
                System.out.println("Você perdeu kkkkkkkkkkkk ");
            } else {
                System.out.println("Jogada inválida!");
            }


            System.out.print("Bora jogar de novo? (s/n): ");
            char resposta = leitor.next().toLowerCase().charAt(0);

            if (resposta != 's') {
                continuar = false;
                System.out.println("Tá bom medroso, pode fugir com o rabinho entre as pernas ");
            }
        }

        leitor.close();
    }

    String nomeJogada(int jogada) {
        switch (jogada) {
            case 1:
                return "Pedra";
            case 2:
                return "Papel";
            case 3:
                return "Tesoura";
            default:
                return "Desconhecido";
        }
    }
}
