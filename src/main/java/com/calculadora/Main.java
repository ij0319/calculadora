package com.calculadora;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String tipoOperacao;
        float num1;
        float num2;
        boolean on = true;

        Scanner scanner = new Scanner(System.in);

        while (on){

            System.out.println("Selecione o tipo de operação ");
            tipoOperacao = scanner.nextLine();

            if(!Objects.equals(tipoOperacao, "+")
                    && !Objects.equals(tipoOperacao, "-")
                    && !Objects.equals(tipoOperacao, "off")
                    && !Objects.equals(tipoOperacao, "*")
                    && !Objects.equals(tipoOperacao, "/")){

                System.out.println("Operacao invalida");
            } else if (Objects.equals(tipoOperacao, "off")) {
                on = false;

            } else {
                System.out.println("Digite o primeiro numero");
                num1 = scanner.nextInt();
                System.out.println("Digite o segundo numero");
                num2 = scanner.nextInt();
                scanner.nextLine();

                switch (tipoOperacao){

                    case "+":
                        Soma soma = new Soma(num1,num2);
                        System.out.println(soma.resultado);
                        break;

                    case "-":
                        Subtracao subtracao = new Subtracao(num1,num2);
                        System.out.println(subtracao.resultado);
                        break;

                    case "*":
                        Multiplicacao multiplicacao = new Multiplicacao(num1,num2);
                        System.out.println(multiplicacao.resultado);
                        break;

                    case "/":
                        Divisao divisao = new Divisao(num1,num2);
                        System.out.println(divisao.resultado);
                        break;
                }
            }

        }
        scanner.close();
    }
}