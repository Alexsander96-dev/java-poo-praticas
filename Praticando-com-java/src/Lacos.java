import java.util.Scanner;

public class Lacos {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        //Carla começou a praticar trilha e deseja saber quantos degraus precisará subir para chegar ao topo de uma
        // escadaria. Ela sobe um degrau por vez e quer um programa que mostre sua subida até o topo. Sua tarefa é criar
        // um programa que receba um número e simule a subida da escadaria.

        System.out.println("Digite a quantidade de degraus: ");
        int degraus = leitura.nextInt();

        for (int i = 1; i <= degraus; i++) {
            System.out.println("Subindo o degrau " + i);
        }
        System.out.println("Parabéns você chegou ao topo.");


        //João recebeu uma lista de valores representando as receitas de sua loja de roupas. Ele quer calcular a soma
        // total dessas receitas para entender o desempenho financeiro semanal.

        int [] valores = {10, 20, 30, 40, 50};
        int soma = 0;

        for (int valor : valores){
            soma += valor;
        }
        System.out.println("A soma total da receita é: " + soma);


        //Maria quer calcular a soma de todos os números pares de 1 a 100. Ela decidiu usar um loop para iterar pelos
        // números e somar apenas aqueles divisíveis por 2. Crie um programa que realize essa tarefa.


         int soma1 = 0;
        for (int i = 0; i <= 100 ; i++) {
            if (i % 2 == 0){
                 soma1 += i;
            }
        }
        System.out.println("A soma dos números pares são: " + soma1);


        //Pedro quer calcular o fatorial de um número. O fatorial de um número é o produto de todos os números inteiros
        // positivos de 1 até o próprio número. Por exemplo, o fatorial de 5 é 5 × 4 × 3 × 2 × 1 = 120. Crie um programa
        // que receba um número e calcule seu fatorial.

        System.out.println("Digite um número: ");
        int numero = leitura.nextInt();
        int fatorial = 1;

        for (int i = 1; i <= numero ; i++) {
             fatorial *= i;
        }
        System.out.println("O fatorial de " + numero + " é: " + fatorial);


        //Carlos tem uma lista de números e quer descobrir qual é o maior valor. Para isso, ele decidiu percorrer a
        // lista comparando cada número com o maior encontrado até o momento. Crie um programa que receba uma lista de
        // números e encontre o maior número.

        System.out.println("Digite os números separados por espaço:");
        String [] numeroStr = leitura.nextLine().split(" ");
        int maior = Integer.MIN_VALUE;

        for (String numStr : numeroStr) {
            int num = Integer.parseInt(numStr);
            if (num > maior) {
                maior = num;
            }
        }
        System.out.println("O maior número é: " + maior);
    }
}
