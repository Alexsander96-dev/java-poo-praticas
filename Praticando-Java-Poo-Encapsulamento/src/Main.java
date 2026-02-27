import java.util.ArrayList;
import java.util.Scanner;
import java.util.Scanner;
public class Main{
    static void main (String[] args){


        //Você está desenvolvendo um sistema para uma oficina mecânica registrar os veículos que chegam para manutenção.
        // Cada carro precisa ser identificado com algumas informações para o controle interno.
        //
        //Crie um programa que:
        //
        //Defina uma classe com os atributos modelo, placa e ano.
        //Defina uma instancia dessa classe através do método construtor.
        //Exiba as informações do veículo no console.

        Carro gol = new Carro("Gol", "ABC-1234", 2020);
        System.out.println("Veiculo cadastrado:");
        System.out.println("Modelo: " + gol.getModelo());
        System.out.println("Placa: " + gol.getPlaca());
        System.out.println("Ano: " + gol.getAno());


        //Você está desenvolvendo um aplicativo de agenda para uma empresa. Os funcionários precisam acessar
        // rapidamente os contatos de clientes e fornecedores, mantendo as informações organizadas e fáceis de localizar.
        //
        //Crie uma classe que:
        //
        //Armazene contatos com nome e telefone em uma lista
        //Permita visualizar todos os contatos cadastrados
        //Formate a exibição para melhor legibilidade

        ArrayList<Contatos> contato = new ArrayList<>();
        contato.add(new Contatos("João Silva", "(11) 99999-0000"));
        contato.add(new Contatos("Luana Santos", "(21) 98888-0000"));
        contato.add(new Contatos("Pedro Oliveira", "(31) 97777-0000"));

        System.out.println("Lista de contatos: ");
        int indice = 1;
        for (Contatos contatos: contato){
            System.out.printf("%d. %s - %s\n",
                    indice++,
                    contatos.getNome(),
                    contatos.getTelefone());
        }




        //Imagine que você é responsável pelo módulo de cadastro de um sistema de gestão de estoque. Durante o processo
        // de entrada de mercadorias, é crítico evitar que produtos sejam registrados com valores inconsistentes, pois
        // isso poderia causar problemas financeiros e operacionais.
        //
        //Seu desafio é implementar uma proteção que impeça a atribuição de preços negativos aos produtos, garantindo
        // que o sistema mantenha dados confiáveis.
        //
        //Crie um programa que:
        //
        //Defina uma classe para representar um produto com nome e preço.
        //Valide se o preço é um valor não negativo antes de atualizá-lo.
        //Se o valor for negativo, então deverá ser redefinido para 0.00.
        //Exiba uma mensagem quando a validação falhar.
        //Por fim, exiba uma mensagem com os dados do produto.

        Produto p1 = new Produto();
        p1.setNomeProduto("Mouse");
        p1.setPreco(-59.90);

        System.out.printf("Produto: %s\nPreco: %.2f\n",
                p1.getNomeProduto(),
                p1.getPreco());



        //Você está desenvolvendo um sistema de autenticação para um aplicativo bancário. Os usuários precisam ter total
        // segurança de que suas senhas não podem ser alteradas sem autorização, mesmo que alguém tenha acesso temporário
        // ao dispositivo.
        //
        //Crie uma classe que:
        //
        //Armazene com segurança a senha do usuário
        //Permita alterar a senha apenas com a confirmação da senha atual
        //Forneça feedback sobre o resultado da operação

        Banco usuario = new Banco("123456");
        usuario.setSenha("123456", "123456789");




        //Imagine que você está desenvolvendo um sistema para dispositivos portáteis, onde precisa monitorar o nível de
        // energia da bateria. O dispositivo deve informar ao usuário o status atual da bateria, garantindo que os
        // valores sempre estejam dentro de um intervalo válido.
        //
        //Crie um programa que:
        //
        //Defina uma classe que armazene o nível da bateria.
        //Permita definir o nível apenas se estiver entre 0 e 100.
        //Forneça uma forma de exibir o status da bateria com base no nível atual:
        //Até 20%: “Bateria fraca”
        //Entre 21% e 79% : “Bateria ok”
        //Igual ou acima de 80%: “Bateria cheia”
        //Instancie essa classe, defina um nível e exiba o status.

        Bateria b = new Bateria();
        b.setNvBateria(85);
        System.out.println("Status " + b.exibirBateria());



        //Você está desenvolvendo um sistema para um banco digital. Os clientes precisam confiar que suas transações
        // serão seguras e que o sistema nunca permitirá que eles gastem mais do que possuem em conta. Seu desafio é
        // garantir essa segurança nas operações financeiras de depositar e sacar.
        //
        //Crie uma classe que:
        //
        //Permita criar contas com titular e saldo inicial.
        //Realize depósitos com valores positivos.
        //Autorize saques apenas quando houver saldo suficiente.
        //Exiba o saldo atualizado após cada operação.

        ContaDigital conta = new ContaDigital("Ana");
        conta.setDeposito(1000.00);
        conta.sacar(1200.00);
        conta.exibirSaldo();




        //Você está desenvolvendo um sistema para uma plataforma de streaming que deseja oferecer recomendações mais
        // precisas aos usuários. Para isso, é importante coletar avaliações confiáveis e calcular médias que reflitam a
        // qualidade real dos filmes.
        //
        //Crie uma classe que:
        //
        //Armazene o título do filme e suas avaliações. As avaliações são armazenadas em uma lista
        //Permita adicionar novas avaliações (apenas entre 1 e 5)
        //Calcule e exiba a média das avaliações com precisão decimal

        Filme matrix = new Filme("Matrix");
        matrix.adicionaNota(5);
        matrix.adicionaNota(4);
        matrix.adicionaNota(5);
        matrix.adicionaNota(3);
        matrix.adicionaNota(4);
        System.out.printf("Média das avaliações para %s: %.2f\n", matrix.getNomeDoFilme(), matrix.calcularMedia());




        //Imagine que você está desenvolvendo um sistema de acesso para um laboratório de informática da escola. Os estudantes precisam autenticar-se com suas credenciais pessoais, mas o sistema deve proteger contra tentativas de adivinhação de senhas.
        //
        //Crie uma classe que:
        //
        //Armazene o login e a senha de forma encapsulada.
        //Um método validarSenha() que receba as credenciais digitadas e retorne se o login foi bem-sucedido.
        //Uma lógica no arquivo principal que utilize a classe Scanner para ler o login e senha digitados, controlando as tentativas com um loop.
        //Bloqueie o acesso após 3 falhas consecutivas.
        //Exiba mensagens informando o resultado da tentativa e quantas restam.






        //Imagine que você está desenvolvendo um sistema de pontuação para uma plataforma de estudos. Cada aluno ganha
        // pontos conforme participa de atividades como assistir aulas, responder quizzes ou completar tarefas. Seu
        // objetivo é criar uma classe que gerencie essa pontuação e determine o nível atual do aluno com base na
        // quantidade total de pontos acumulados.
        //
        //Crie uma classe que:
        //
        //Armazene os atributos nome, pontos e nível.
        //Implemente um método ganharPontos() para adicionar pontos ao aluno.
        //O nível do aluno deve subir conforme a pontuação total:
        //Nivel 1: 0 a 99 pontos
        //Nível 2: 100 a 199 pontos
        //Nível 3: 200 a 299 pontos
        //E assim por diante (a cada 100 pontos, sobe de nível)
        //Implemente um método exibirStatus() que mostre o nome, pontos e nível atual.

        Estudante e1 = new Estudante("Ana");
        e1.ganharPontos(120);
        e1.exibirPontuacao();




        Personagem naruto = new Personagem("Naruto");
        naruto.descansar(200);
        naruto.usarEnergia(150);
        naruto.exibirStatus();
    }
}



