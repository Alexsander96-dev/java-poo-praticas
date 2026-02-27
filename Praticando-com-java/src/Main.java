import java.util.Scanner;

import static java.lang.Math.round;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        //Escreva um programa que
        //declare variáveis para o seu nome, idade, altura e se você é estudante,
        // utilizando os tipos apropriados, e depois exiba os valores armazenados.

        String nome = "Alexsander";
        int idade = 29;
        double altura = 1.75;
        boolean estudante = true;

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Estudante: " + estudante);


        // Você está desenvolvendo um sistema de gerenciamento de estoque que exige que as quantidades dos produtos sejam registradas como números inteiros.
        // Isso ocorre porque um estoque físico não pode conter frações de um item, por exemplo, não faz sentido ter "19.5" unidades de um produto.
        // No entanto, os dados disponíveis atualmente estão no formato double, que permite valores decimais.

        //Para atender às exigências do sistema,
        // crie um programa que converta a quantidade de double para int, garantindo que os valores sejam adequados ao formato aceito.

        double valorDouble = 19.5;

        int valorInteiro = (int) valorDouble;
        System.out.println("O valor inteiro do produto é: " + valorInteiro);


        //Você está desenvolvendo um aplicativo que calcula a média de notas dos alunos.
        // Para isso, você precisa armazenar as notas em variáveis do tipo double.
        // Você decide criar três variáveis chamadas nota1, nota2 e nota3, e atribuir a elas os valores 7.5, 8.0 e 9.0,
        // respectivamente e em seguida, calcular a média e exibi-la na tela.

        //Para resolver essa tarefa, você deve criar um programa que:

        //Declare as variáveis nota1, nota2 e nota3
        //Atribua os valores mencionados.
        //Calcule a média das notas.
        //Imprima o resultado na tela.

        double nota1 = 7.5;
        double nota2 = 8.0;
        double nota3 = 9.0;

        double media = (nota1 + nota2 + nota3) / 3;
        System.out.println("A média das notas e: " + media);


        //Você está desenvolvendo um sistema de monitoramento de temperatura para uma estufa de plantas.
        // Você recebe os dados de temperatura em graus Celsius, mas precisa exibi-los em Fahrenheit
        // para um relatório que será enviado para um cliente nos Estados Unidos.

        //Crie um programa que receba uma temperatura em graus Celsius (int) e exiba a temperatura convertida em graus Fahrenheit (double).
        // A fórmula para conversão é:

        //Fahrenheit = (Celsius * 9 / 5) + 32

        int celsius = 20;
        double fahrenheit = (int) (celsius * 9 / 5) + 32;

        System.out.println("A temperatura " + celsius + "Graus, em Fahrenheit e: " + fahrenheit);


        //Você está iniciando suas atividades como pessoa desenvolvedora e
        // foi designado para criar um programa de cadastro de livros que será escolhida através de um único caractere.
        // O sistema armazenar em variáveis:
        //
        //Título
        //Autor
        //Número de páginas
        //Preço de um livro
        //Categoria do livro As categorias disponíveis são:
        //F - Ficção
        //N - Não-ficção
        //T - Tecnologia
        //H - História
        //Escreva um programa que armazene em variáveis as
        // informações de um livro e com base na categoria armazenada exiba uma mensagem de confirmação
        // de acordo com o que foi escolhido.

        String titulo = "O pequeno Princípe";
        String autor = "Antoine de Saint-Exupéry";
        int numeroDePaginas = 96;
        double precoLivro = 39.90;
        char categoria = 'F';

        String categoriaDescricao = "";

        if (categoria == 'F') {
            categoriaDescricao = "Ficção";
        } else if (categoria == 'N') {
            categoriaDescricao = "Não-Ficção";
        } else if (categoria == 'T') {
            categoriaDescricao = "Tecnologia";
        } else if (categoria == 'H') {
            categoriaDescricao = "História";
        } else {
            System.out.println("Categoria inválida");
        }
        System.out.println("Livro cadastrado: " + titulo + " de " + autor + ". Ele possui " + numeroDePaginas +
                " Páginas, custa R$" + precoLivro + ", e pertence a categoria " + categoriaDescricao + ".");

        //Você trabalha em um e-commerce e precisa classificar os produtos em diferentes categorias com base no preço.
        //
        //Escreva um programa que classifique um produto em uma categoria com base em um preço e exiba a categoria
        // correspondente, conforme as seguintes regras:
        //
        //Econômico: preço até R$ 50,00.
        //Intermediário: preço entre R$ 50,01 e R$ 200,00.
        //Premium: preço acima de R$ 200,00.


        double precoProduto = 201.00;

        if (precoProduto <= 50.00) {
            System.out.println("Categoria do produto: Econômico");
        } else if (precoProduto > 50.00 && precoProduto <= 200.00) {
            System.out.println("Categoria do produto: Intermediário");
        } else {
            System.out.println("Categoria do produto: Premium");
        }

        //Você está desenvolvendo um jogo e quer um programa que determine se um número é par ou ímpar.
        //
        //Escreva um programa que classifique um número e exiba uma mensagem informando se o número é par ou ímpar.

        int numero = 7;

        if (numero % 2 == 0) {
            System.out.println("O número " + numero + " e par.");
        } else {
            System.out.println("o número " + numero + " e impar.");
        }


        //Você está organizando uma viagem internacional e precisa converter uma quantia em reais (R$) para dólares
        // americanos (US$) com base na taxa de câmbio atual. A taxa utilizada no momento é de R$ 5,25 para cada US$ 1.
        //
        //Crie um programa que realize a conversão para dólares usando a taxa de câmbio e exiba o valor convertido.

        double valorReias = 451.50;
        double taxaCambio = 5.21;
        double conversaoDolares = valorReias / taxaCambio;
        double conversaoArredodada = Math.round(conversaoDolares);
        System.out.println("O valor em doláres e: US$" + conversaoArredodada);


        //Você está desenvolvendo um programa que precisa verificar se uma pessoa é maior de idade ou não.
        // O programa deve exibir uma mensagem informando se a pessoa pode ou não acessar um determinado conteúdo restrito.
        // No entanto, você cometeu um erro ao implementar a lógica de verificação e precisa corrigir isso.
        //
        //Sua tarefa é:
        //
        //Identificar e corrigir o erro de escopo de variáveis no código.
        //Garantir que o programa exiba a mensagem correta com base na idade da pessoa, no código abaixo a saída será Você é menor de idade.

        int idade2 = 18;
        String mensagem;
        if (idade2 >= 18) {
            mensagem = "Você é maior de idade.";

        } else {
            mensagem = "Você é menor de idade.";
        }
        System.out.println(mensagem);


        //Você está planejando uma viagem de carro e deseja calcular quantos quilômetros poderá percorrer com o
        // combustível disponível no tanque. Para isso, você precisa considerar:
        //
        //O consumo médio do veículo (km/l)
        //A capacidade total do tanque de combustível (litros)
        //A quantidade de combustível disponível no momento (litros)
        //A distância da viagem planejada (km)
        //Com essas informações, o programa deverá calcular:
        //
        //A autonomia máxima do carro (quantos quilômetros pode percorrer com um tanque cheio).
        //A autonomia atual, baseada na quantidade de combustível disponível.
        //Se a quantidade de combustível atual será suficiente para percorrer um determinado trajeto informado pelo usuário.

        double consumoMedio = 12.5; // O carro faz 12,5 km por litro
        double capacidadeTanque = 50; // O tanque tem capacidade para 50 litros
        double combustivelAtual = 15; // Há 20 litros disponíveis
        double distanciaViagem = 200; // A viagem planejada tem 200 km

        double autonomiaMaxima = consumoMedio * capacidadeTanque;
        double autonomiaAtual = consumoMedio * combustivelAtual;

        if (autonomiaAtual >= distanciaViagem) {
            System.out.println("Autonomia máxima: " + autonomiaMaxima + " Autonomia Atual: " + autonomiaAtual +
                    " Você conseguira completar sua viagem. ");
        } else {
            System.out.println("Autonomia máxima: " + autonomiaMaxima + " Autonomia Atual: " + autonomiaAtual +
                    " Você não conseguirá completar a viagem, reabasteça antes.");
        }

        //Julia é professora e precisa de um programa que ajude a determinar se um aluno foi aprovado na disciplina. A regra da escola é:
        //
        //O estudante é aprovado se média final é maior ou igual a 7.0.
        //
        //Se a média for entre 5.0 e 6.9, está de recuperação.
        //
        //Se for abaixo de 5.0, está reprovado.
        //
        //Crie um programa que, a partir de uma variável media, exiba a situação do estudante conforme as regras da escola.

        System.out.println("Digite a primeira nota: ex(7.5)");
        double nota01 = leitura.nextDouble();

        System.out.println("Digite a segunda nota: ");
        double nota02 = leitura.nextDouble();


        media = (nota01 + nota02) / 2;

        if (media < 5.0) {
            System.out.println("O estudante teve " + media + " e foi reprovado.");
        } else if (media >= 5.0 && media <= 6.9) {
            System.out.println("O estudante teve " + media + " e está em recuperação.");
        } else {
            System.out.println("O estudante teve " + media + " e foi aprovado.");
        }

        //Jéssica trabalha no setor de TI de uma empresa e precisa garantir a segurança dos acessos ao sistema interno.
        // Os funcionários utilizam uma senha fixa para acessar suas contas, e o sistema deve verificar se
        // a senha inserida está correta.
        //
        //Ajude Jéssica a criar um programa que, com base em uma senha pré-definida, por exemplo: 123456, verifique se
        // o que o usuário digitou está correto ou não. O programa deve comparar a tentativa com a senha correta e
        // exibir se o acesso foi permitido ou negado.

        int senha = 123456;

        System.out.println("Digite sua senha: (6 números)");
        int senha1 = leitura.nextInt();

        if (senha == senha1) {
            System.out.println("Acesso Permitido.");
        } else {
            System.out.println("Acesso negado.");
        }

        //Pedro está aprendendo Java e se deparou com um problema: ele precisa criar um programa que compare dois
        // números inteiros fornecidos pelo usuário e informe qual é o maior ou se são iguais. Mas, ele está com
        // dificuldades para implementar a lógica de comparação e exibir o resultado corretamente.
        //
        //Ajude Pedro a resolver esse problema! Crie um programa que solicite ao usuário dois números inteiros,
        // compare-os e exiba uma mensagem indicando qual é o maior ou se ambos são iguais.

        System.out.println("Digite um número inteiro: ");
        int primeiroNumero = leitura.nextInt();

        System.out.println("Digite outro número inteiro: ");
        int segundoNumero = leitura.nextInt();

        if (primeiroNumero > segundoNumero) {
            System.out.println("O maior número e: " + primeiroNumero);
        } else if (segundoNumero > primeiroNumero) {
            System.out.println("O maior numero e: " + segundoNumero);
        } else {
            System.out.println("Os numeros: " + primeiroNumero + " e " + segundoNumero + " São iguais.8");
        }

        //Marcos trabalha em uma loja e precisa verificar se um cliente tem direito a um desconto de 10% em sua compra.
        // O desconto é aplicado apenas se o valor da compra for maior ou igual a R$ 100,00. Para isso, ele quer um
        // programa que permita inserir o valor da compra e exiba se o desconto foi aplicado ou não, juntamente com o
        // novo valor após o desconto, caso aplicável.
        //
        //Com base nesse cenário, crie um programa que receba o valor da compra e exiba uma mensagem informando se o
        // desconto foi aplicado ou não.

        System.out.println("Digite o valor da compra: ");
        double compra = leitura.nextDouble();

        if (compra >= 100.00) {
            double desconto = compra * 0.10;
            double compraComDesconto = compra - desconto;
            System.out.println("\nDesconto de 10% aplicado.");
            System.out.println("\nNovo Valor = " + compraComDesconto);
        } else {
            System.out.println("Nenhum desconto aplicado.");
            System.out.println("Valor total = " + compra);
        }

    }
}