import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Lacos2 {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);


        //Carlos tem uma lista de números e quer descobrir qual é o maior valor. Para isso, ele decidiu percorrer a
        // lista comparando cada número com o maior encontrado até o momento. Crie um programa que receba uma lista de
        // números e encontre o maior número.

        System.out.println("Digite os números separados por espaço:");
        String[] numeroStr = leitura.nextLine().split(" ");
        int maior = Integer.MIN_VALUE;

        for (String numStr : numeroStr) {
            int num = Integer.parseInt(numStr);
            if (num > maior) {
                maior = num;
            }
        }
        System.out.println("O maior número é: " + maior);

        //Leonardo trabalha no setor de segurança de um sistema bancário e precisa garantir que os usuários tenham um
        // número limitado de tentativas para inserir a senha corretamente. Se o usuário errar a senha 3 vezes seguidas,
        // sua conta deve ser bloqueada temporariamente.
        //
        //Com base nesse cenário, crie um programa que peça uma senha ao usuário e permita até 3 tentativas de erro
        // antes de bloquear o acesso. Se o usuário digitar corretamente antes disso, o sistema deve conceder o
        // acesso imediatamente.


        final String senhaValida = "1234";


        for (int tentativas = 3; tentativas > 0; tentativas--) {
            System.out.println("Digite sua senha: ");
            String senha = leitura.nextLine();

            if (senha.equals(senhaValida)) {
                System.out.println("Senha correta. Acesso permitido");
                break;
            } else if (tentativas > 1) {
                System.out.println("Senha incorreta. Você tem " + (tentativas - 1) + " tentativas restantes. ");
            } else {
                System.out.println("Conta bloqueada temporariamente.");
            }
        }

        //Um sistema de cadastro exige que os usuários informem um nome válido. No entanto, alguns usuários tentam
        // deixar o campo em branco ou inserir nomes muito curtos. O sistema precisa garantir que o nome tenha pelo
        // menos 3 caracteres antes de prosseguir com o cadastro.
        //
        //Com base nesse cenário, crie um programa que continue pedindo um nome até que o usuário insira um valor válido
        // com pelo menos 3 caracteres.


        String nome;

        do{
            System.out.println("Digite seu nome: ");
            nome = leitura.nextLine();
            if (nome.length() < 3) {
                System.out.println("Nome Inválido. Digite novamente. ");
            }
        }while (nome.length() < 3);
            System.out.println("Nome " + nome + " cadastrado com sucesso.");



            //Ana é professora de matemática e está sempre curiosa sobre as respostas de seus alunos. Hoje, ela propôs
        // um exercício no qual os alunos devem contar quantos números positivos e negativos existem em uma sequência de
        // números fornecida por ela.
        //
        //Ela quer que os alunos criem um programa que permita **inserir vários números, um por vez, e que pare quando o
        // número "fim" for digitado. **

        int positivo = 0;
        int negativo = 0;

        while (true){
            System.out.println("Digite um numero (ou 'fim' para encerrar): ");
            String entrada = leitura.nextLine();

            if (entrada.equals("fim")){
                break;
            }

            int numero2 = Integer.parseInt(entrada);

            if (numero2 > 0){
                positivo ++;
            } else if (numero2 < 0) {
                negativo ++;
            }
        }

        System.out.println("Numero positivos: " + positivo);
        System.out.println("Numero negativos: " + negativo);


        //Gustavo está desenvolvendo um jogo educativo de matemática e deseja um sistema que exiba os números de 1 até
        // um valor definido pelo usuário, ignorando aqueles que terminam em 5. Essa mecânica tem o objetivo de tornar o
        // jogo mais desafiador e imprevisível.
        //
        //Com base nesse cenário, crie um programa que conte de 1 até um número digitado pelo usuário, mas ignore números
        // terminados em 5.
        //
        //Dica: Para saber se um número termina em 5, sempre dividimos ele por 10 e verificamos o resto da divisão. Se o
        // resto for 5, significa que o número termina em 5.

        System.out.println("Digite um número: ");
        int numero1 = leitura.nextInt();

        for (int i = 1; i <= numero1; i++) {
            if (i % 10 == 5){
                continue;
            }
            System.out.println( i + " ");
        }


        //Maria está preparando um evento de aniversário e quer organizar a lista de convidados. Ela precisa de um
        // sistema que:
        //
        //Exiba a lista de convidados já cadastrados caso o usuário digite "ver".
        //Adicione novos nomes à lista, caso o nome não esteja lá.
        //Caso o nome já esteja na lista, o programa deve informar que o nome já foi registrado.
        //O programa deve permitir que Maria continue a adicionar nomes até ela digitar "sair".


        ArrayList<String> convidados = new ArrayList<>();

        while (true){
            System.out.println("Digite o nome do convidado (ou 'ver' para visualização da lista ou 'sair' para encerrar)");
            String nome4 = leitura.nextLine().trim();

            if (nome4.equalsIgnoreCase("sair")){
                System.out.println("Programa finalizado. ");
                break;
            }

            if (nome4.equalsIgnoreCase("ver")){
                System.out.println("lista atualizada de convidados: " + convidados);
                continue;
            }

            boolean jaExiste = false;
            for (String convidado : convidados) {
                if (convidado.toLowerCase().equals(nome4.toLowerCase())) {
                    jaExiste = true;
                    break;
                }
            }

                if (jaExiste) {
                    System.out.println("o nome " + nome4 + " já está na lista de convidados: ");
                }else {
                    convidados.add(nome4);
                    System.out.println(nome4 + " foi adicionado a lista de convidados. ");
                }

        }
    }
}

