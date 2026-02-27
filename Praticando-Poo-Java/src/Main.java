import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main(String[] args) {

        //Imagine que você é responsável pelo controle de estoque de uma loja de informática que está expandindo seus
        // negócios. Com o aumento da demanda, é importante manter um registro organizado e preciso de todos os produtos
        // disponíveis. Sua tarefa é criar um sistema que armazene as informações de cada item e gere um relatório para
        // facilitar a gestão do estoque.
        //
        //Sua tarefa é criar uma classe que:
        //
        //Represente um produto com os atributos nome, preço e quantidade.
        //Implemente um método que mostre os dados formatados, garantindo que o preço seja exibido com duas casas decimais.


        ProdutoLoja produto1 = new ProdutoLoja();
        produto1.nome = "Mouse gamer";
        produto1.preco = 159.90;
        produto1.quantidade = 25;

        produto1.informacoesFormatada();


        //Imagine que você está criando um sistema de catalogação para uma biblioteca. Seu objetivo é desenvolver uma
        // estrutura que armazene dados de obras literárias e as exiba em um formato padronizado, facilitando a consulta
        // por outros leitores.
        //
        //Crie um programa que:
        //
        //Defina uma classe com os atributos título, autor e páginas.
        //Implemente um método que use printf para mostrar os dados no formato: "[TÍTULO]" de [AUTOR] com [PÁGINAS] páginas.


        Livros livro1 = new Livros();
        livro1.titulo = "O Guia do Mochileiro das Galáxias";
        livro1.autor = "Douglas Adams";
        livro1.paginas = 208;

        livro1.informacoeslivro();



        //Imagine que você está desenvolvendo um sistema de conta digital onde os usuários podem realizar transações
        // financeiras. Em determinadas situações, como encerramento de conta, é necessário zerar o saldo disponível.
        //
        //Crie um programa que:
        //
        //Defina uma classe com o atributo saldo.
        //Implemente um método que redefine o valor do saldo para 0.0.
        //Implemente um método que mostra o saldo atual formatado.

        ContaBancaria conta1 = new ContaBancaria();
        conta1.saldo = 1579.42;

        conta1.exibirSaldo();
        conta1.zerarSaldo();
        conta1.exibirSaldo();


        //Imagine que você faz parte de uma equipe de agricultura tecnológica responsável por monitorar estufas
        // inteligentes. Cada setor possui sensores que coletam dados críticos para o crescimento das plantas. Seu
        // desafio é desenvolver um sistema que não apenas registre a temperatura, mas também alerte quando as condições
        // saírem do ideal, garantindo a saúde das culturas.
        //
        //Crie uma classe que:
        //
        //Possua os atributos local, indicando o setor monitorado, e temperatura atual, armazenando a última medição.
        //Implemente um método que mostre:
        //O local do sensor.
        //A temperatura formatada com uma casa decimal.
        //Um alerta se a temperatura ultrapassar 37.5ºC.

        SensorDeTemperatura sensor1 = new SensorDeTemperatura();
        sensor1.local = "Setor A";
        sensor1.temperaturaAtual = 39.2;
        sensor1.informacoesEstufa();


        //Imagine que você está desenvolvendo um sistema acadêmico simplificado para auxiliar professores no
        // acompanhamento de alunos. Seu desafio é criar uma solução que automatize o cálculo de médias e forneça
        // rapidamente o resultado, eliminando a necessidade de cálculos manuais e reduzindo erros.
        //
        //Crie uma classe que:
        //
        //Represente os alunos com os atributos nome, nota 1´ e nota 2`.
        //Implemente um método que:
        //Calcule a média das notas.
        //Exiba o nome do aluno, suas notas e a média (com uma casa decimal).
        //Indique se o aluno foi aprovado (média >= 7) ou reprovado.


        BoletimEscolar aluno1 = new BoletimEscolar();
        aluno1.nomeAluno = "João Silva";
        aluno1.nota1  = 5.1;
        aluno1.nota2 = 6.2;

        aluno1.situacaoAluno();




        //Você está desenvolvendo um sistema de controle de colaboradores para uma empresa de tecnologia. Às vezes, é
        // necessário atualizar o cargo e o nível de acesso de um funcionário devido a promoções ou mudanças de
        // departamento. Seu programa deve permitir essas alterações e mostrar as informações atualizadas.
        //
        //Crie uma classe que:
        //
        //Represente um colaborador com os atributos nome, cargo e nivel de acesso.
        //Implemente um método que permita alterar o cargo e o nível de acesso.
        //Exiba no console as informações antes e depois da atualização.


        Funcionario funcionario = new Funcionario();
        funcionario.nomeFuncionario = "Júlia Oliveira";
        funcionario.cargo = "Desenvolvedora Júnior";
        funcionario.nivelDeAcesso = 1;

        funcionario.atualizarDados("Desenvolvedor Pleno", 2);
        


        //Você está desenvolvendo um sistema de gerenciamento de tarefas pessoais para ajudar usuários a organizar suas
        // atividades diárias. Cada tarefa precisa ser registrada com uma descrição e um status que indique se já foi
        // concluída ou não. Seu objetivo é criar uma estrutura que armazene essas tarefas e permita visualizá-las.
        //
        //Crie um programa que:
        //
        //Defina uma classe com os atributos descrição e concluída.
        //Implemente um método que mostre a descrição da tarefa e seu status.
        //Crie uma lista de tarefas e exiba todas as tarefas cadastradas. Dica: use ArrayList.

        TarefasPessoais t1 = new TarefasPessoais();
        t1.descricao = "Estudar Java";
        t1.concluida = false;

        TarefasPessoais t2 = new TarefasPessoais();
        t2.descricao = "Fazer exercícios";
        t2.concluida = true;

        List<TarefasPessoais> lista = new ArrayList<>();
        lista.add(t1);
        lista.add(t2);

        for (TarefasPessoais t : lista){
            t.statusTarefa();
        }




        //Você está desenvolvendo um sistema de gerenciamento para uma loja de roupas e precisa garantir que o estoque
        // seja atualizado corretamente a cada venda realizada. Seu programa deve processar as vendas e alertar quando
        // não houver produtos suficientes no estoque.
        //
        //Crie um programa que:
        //
        //Defina uma classe com os atributos nome e quantidade.
        //Implemente um método que:
        //Subtraia a quantidade vendida do estoque se houver disponibilidade.
        //Exiba uma mensagem formatada com o saldo atual usando printf
        //Exiba um alerta “Estoque insuficiente” quando não for possível atender a venda.


        EstoqueDeRoupas item = new EstoqueDeRoupas();
        item.nomeProduto = "Camiseta";
        item.quantidadeProduto = 10;

       item.vender(3);
       item.vender(8);




       //Imagine que você está desenvolvendo um sistema de controle de devoluções para uma livraria. Quando um livro é
        // devolvido com atraso, é necessário calcular o valor da multa conforme os dias de atraso.
        //
        //Crie um programa que:
        //
        //Defina uma classe com os atributos título e dias de atraso.
        //Implemente um método que:
        //Cobre R$ 2,50 por dia de atraso.
        //Retorne o valor total da multa.
        //Implemente um método que mostre o título e o valor da multa formatado.


        ControleLivros pedido = new ControleLivros();
        pedido.nomeDoLivro = "Dom Casmurro";
        pedido.diasDeAtraso = 365;

        pedido.exibirDetalhes();


        //ocê está desenvolvendo o sistema de checkout de um e-commerce de produtos eletrônicos. Seu desafio é calcular
        // o valor total do carrinho de compras, considerando que cada produto pode ter quantidades diferentes e
        // preços variados.
        //
        //Crie um programa que:
        //
        //Defina uma classe com os atributos nome, preço e quantidade.
        //Implemente um método que retorne o valor total do item (preço x quantidade).
        //Crie uma lista de item e calcule o valor total da compra.

        ItemCarrinho i1 = new ItemCarrinho();
        i1.nome1 = "Teclado";
        i1.precoProduto = 120.0;
        i1.quantidade = 1;

        ItemCarrinho i2 = new ItemCarrinho();
        i2.nome1 = "Mouse";
        i2.precoProduto = 60.0;
        i2.quantidade = 2;

        List<ItemCarrinho> lista2 = new ArrayList<>();
        lista2.add(i1);
        lista2.add(i2);

        double totalCompra = 0;
        for (ItemCarrinho item2 : lista2){
            totalCompra += i1.calculaItem();
        }
        System.out.printf("Total da compra: R$ %.2f%n", totalCompra);
    }
}