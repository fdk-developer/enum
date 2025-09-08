import enumeration.OperacaoEnum;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.printf("Calculadora com Enum");

        var scanner = new Scanner(System.in);
        var opcao = -1;

        while (opcao != 5) {
            System.out.println("Escolha a opção");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtrair");
            System.out.println("3 - Multiplicar");
            System.out.println("4 - Dividir");
            System.out.println("5 - Sair");

            opcao = scanner.nextInt();

            if (opcao > 5 || opcao < 1) {
                System.out.println("Selecione uma opção válida");
                continue;       // volta no laço
            }

            if (opcao == 5) break;

            //var opcaoSelecionada = OperacaoEnum.valueOf("SOMA"); // aqui busca pela string
            var opcaoSelecionada = OperacaoEnum.values()[opcao -1];  // busca pelo indice no enum

            System.out.println("Informe o primeiro valor:");
            var valor1 = scanner.nextInt();

            System.out.println("Informe o segundo valor:");
            var valor2 = scanner.nextInt();

            var resultado = opcaoSelecionada.getCalcular().apply(valor1, valor2);
            //System.out.printf("%s %s %s = %s \n", valor1, OperacaoEnum.values()[opcao-1], valor2, resultado);

            System.out.printf("%s %s %s = %s \n", valor1, opcaoSelecionada.getSimbolo(), valor2, resultado);

            //System.out.println(opcaoSelecionada);
        }




    }
}