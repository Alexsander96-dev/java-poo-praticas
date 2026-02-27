import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        //Carlos trabalha em uma empresa de logística que opera apenas de segunda a sexta, sem atividades nos finais
        // de semana. Para evitar confusões, ele precisa de um programa que, ao receber um dia da semana,
        // informe se é um dia útil ou não.
        //
        //Crie um programa que receba um dia da semana (em letras minúsculas) e exiba uma mensagem indicando se
        // é um dia útil ou não.

        System.out.println("Digite o dia da semana: (Em letras maiúsculas) ");
        String diaSemana = leitura.nextLine().toLowerCase();

        if (diaSemana.equals("sabado") || diaSemana.equals("domingo") ){
            System.out.println(diaSemana + " Não é dia útil.");
        }else {
            System.out.println(diaSemana + " É dia útil.");
        }


        //Emerson trabalha em um banco e precisa verificar se um número digitado pelo cliente está dentro da
        // faixa permitida de valores para um empréstimo, que vai de 1000 a 5000 reais.
        //
        //Crie um programa que receba um valor e exiba se ele está dentro do intervalo permitido ou não.


        System.out.println("Digite o valor do empréstimo: ");
        int valor = leitura.nextInt();

        if (valor < 1000){
            System.out.println("O valor " + valor + " , não esta dentro do intervalo para empréstimo.");
        }else if ( valor <= 5000){
            System.out.println("Valor está dentro do intervalo para empréstimo.");
        }



        //Marcos está estudando geometria e precisa verificar se três lados podem formar um triângulo. Para que três
        // lados formem um triângulo, a soma de dois lados deve ser maior que o terceiro lado. Ele quer um programa
        // que receba três lados e exiba uma mensagem informando se os lados podem formar um triângulo ou não.
        //
        //Com base nesse cenário, crie um programa que receba três lados e exiba uma mensagem informando se os
        // lados podem formar um triângulo ou não.

        System.out.println("Digite o primeiro lado: ");
        int lado1 = leitura.nextInt();

        System.out.println("Digite o segundo lado: ");
        int lado2 = leitura.nextInt();

        System.out.println("Digite o terceiro lado: ");
        int lado3 = leitura.nextInt();

        if (lado1 + lado2 > lado3 && lado1 + lado3 > lado2 && lado2 + lado3 > lado1){
            System.out.println("Os lados podem formar um triângulo.");
        }else{
            System.out.println("Os lados NÃO podem formar um triângulo.");
        }


        //Maria trabalha em um banco de sangue e precisa verificar se um doador é compatível para doar sangue.
        // Para ser compatível, o doador deve atender aos seguintes critérios:
        //
        //Ter entre 18 e 65 anos.
        //
        //Pesar mais de 50 kg.
        //
        //Ela deseja um programa que receba a idade e o peso do doador e informe se ele é compatível para doar sangue.
        // Se não for, o programa deve indicar qual critério não foi atendido.


        System.out.println("Digite a idade do doador: ");
        int idade = leitura.nextInt();

        System.out.println("Digite o peso do doador: ");
        double peso = leitura.nextDouble();

        boolean idadeValida = idade >= 18 && idade <= 65;
        boolean pesoValido = peso > 50;

        if (idadeValida && pesoValido){
            System.out.println("o doador é compatível.");
        }else{
            System.out.println("O doador não e compatível.");
        }if(!idadeValida){
            System.out.println("Motivo: Deve ter entre 18 e 65 anos");
        }if (!pesoValido){
            System.out.println("Motivo: Deve pesar mais de 50kg.");
        }


        //João está desenvolvendo um sistema de segurança para uma empresa. Para acessar o sistema, o usuário precisa fornecer:
        //
        //Um código de acesso numérico (o código correto é 2023).
        //
        //Um nível de permissão numérico (os níveis válidos são 1, 2 ou 3).
        //
        //O sistema só permitirá o acesso se:
        //
        //O código de acesso estiver correto.
        //
        //O nível de permissão for válido (1, 2 ou 3).
        //
        //Caso contrário, o acesso será negado, e o programa deve informar o motivo (código incorreto, nível de
        // permissão inválido ou ambos).
        //
        //Crie um programa que receba o código de acesso e o nível de permissão e exiba uma mensagem indicando se o
        // acesso foi permitido ou negado, além do motivo, se for o caso.


        System.out.println("Digite o código de acesso: ");
        int codigoAcesso = leitura.nextInt();

        System.out.println("Digite o nível de permissão: ");
        int nivelPermissao = leitura.nextInt();

         boolean codigoValido = codigoAcesso == 2023;
         boolean permissaoValida = nivelPermissao == 1 || nivelPermissao == 2 || nivelPermissao == 3;

        if (codigoValido && permissaoValida){
            System.out.println("Acesso permitido. Bem vindo ao sistema! ");
        }else{
            System.out.println("Acesso negado. Motivo(s): ");
             if (!codigoValido){
            System.out.println("- Código de acesso incorreto. ");
            } if (!permissaoValida){
            System.out.println("- Nível de permissão inválida. ");
            }
        }
    

    }
}
