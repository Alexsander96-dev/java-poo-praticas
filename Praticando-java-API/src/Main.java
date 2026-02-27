import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Alexsander");
        pessoa.setIdade(29);

        Pessoa menina = new Pessoa();
        menina.setNome("Mirella");
        menina.setIdade(9);

        Pessoa menino = new Pessoa();
        menino.setNome("Mathias");
        menino.setIdade(7);

        ArrayList <Pessoa> listaDePessoas = new ArrayList<>();
        listaDePessoas.add(pessoa);
        listaDePessoas.add(menina);
        listaDePessoas.add(menino);

        System.out.println(pessoa.toString()); // alterando o toString()
        System.out.println("\nQuantas pessoas tem na lista? " + listaDePessoas.size() + " Pessoas"); // pegando o tamanho da lista
        System.out.println("\nPrimeira pessoa da lista: " + listaDePessoas.get(0)); // usando get para pegar o primeiro nome da lista
        System.out.println(listaDePessoas); // imprimindo a lista, depois do metodo toString alterado.


        Produto sabonete = new Produto("Lux", 1.99F, 4);

        Produto detergente = new Produto("Ypê",3.99F, 5 );

        Produto sabaoEmPo = new Produto("Omo", 19.99F, 2 );

        ArrayList <Produto> listaDeObjetos = new ArrayList<>();
        listaDeObjetos.add(sabonete);
        listaDeObjetos.add(detergente);
        listaDeObjetos.add(sabaoEmPo);

        double somaPrecos = 0;
        for (Produto produto : listaDeObjetos){
            somaPrecos += produto.getPreco();
        }

        double precoMedio = somaPrecos / listaDeObjetos.size();
        System.out.println("Preço medio dos produtos: " + precoMedio);


        System.out.println("\n" + listaDeObjetos);

        ProdutoPerecivel carne = new ProdutoPerecivel("Picanha", 49.99F, 3, "29/08/1996");
        System.out.println(carne);


        ArrayList<String> listaStrings = new ArrayList<>();
        listaStrings.add("Java");
        listaStrings.add("Phyton");
        listaStrings.add("C#");

        for (String elemento : listaStrings) { // Usando o foreacht para percorrer a lista e imprimir cada elemento da lista
            System.out.println(elemento);
        }
        class Animal{}
        class Cachorro extends Animal{}


        Animal animal = new Cachorro();

        if (animal instanceof Cachorro) {
            Cachorro cachorro = (Cachorro) animal;
            System.out.println("É um cachorro!");
        } else {
            System.out.println("Não é um cachorro");
        }




        interface Forma {
            double calcularArea();
        }

        class Circulo implements Forma {
            double raio;

            @Override
            public double calcularArea() {
                return Math.PI * raio * raio;
            }
        }

        class Quadrado implements Forma {
            double lado;

            @Override
            public double calcularArea() {
                return lado * lado;
            }
        }
                Circulo circulo = new Circulo();
                circulo.raio = 5;

                Quadrado quadrado = new Quadrado();
                quadrado.lado = 4;

                // Lista de formas
                ArrayList<Forma> listaFormas = new ArrayList<>();
                listaFormas.add(circulo);
                listaFormas.add(quadrado);

                // Calcular e imprimir a área de cada forma
                for (Forma forma : listaFormas) {
                    System.out.println("Área: " + forma.calcularArea());
                }


        class ContaBancaria {
            private int numeroConta;
            private double saldo;

            public ContaBancaria(int numeroConta, double saldo) {
                this.numeroConta = numeroConta;
                this.saldo = saldo;
            }

            public int getNumeroConta() {
                return numeroConta;
            }

            public double getSaldo() {
                return saldo;
            }
        }

                ContaBancaria conta1 = new ContaBancaria(101, 1500.0);
                ContaBancaria conta2 = new ContaBancaria(102, 2500.0);
                ContaBancaria conta3 = new ContaBancaria(103, 1800.0);

                ArrayList<ContaBancaria> listaContas = new ArrayList<>();
                listaContas.add(conta1);
                listaContas.add(conta2);
                listaContas.add(conta3);

                ContaBancaria contaMaiorSaldo = listaContas.get(0);
                for (ContaBancaria conta : listaContas) {
                    if (conta.getSaldo() > contaMaiorSaldo.getSaldo()) {
                        contaMaiorSaldo = conta;
                    }
                }

                System.out.println("Conta com o maior saldo - Número: " + contaMaiorSaldo.getNumeroConta() +
                        ", Saldo: " + contaMaiorSaldo.getSaldo());



        List<Integer> numInteiros = new ArrayList<>();
        numInteiros.add(2);
        numInteiros.add(10);
        numInteiros.add(1);
        numInteiros.add(18);
        numInteiros.add(8);
        numInteiros.add(14);
        numInteiros.add(22);


        System.out.println("Antes da ordenação");
        System.out.println(numInteiros);
        Collections.sort(numInteiros);
        System.out.println("Depois da ordenação");
        System.out.println(numInteiros);

        //Criando uma lista do tipo Array
        // adicionando titulos diretamente na lista com o new.
        List<Titulo> listaFilme = new ArrayList<>();
        listaFilme.add(new Titulo("Matrix"));
        listaFilme.add(new Titulo("Avatar"));
        listaFilme.add(new Titulo("X-Men"));

        //Ordenando a lista
        Collections.sort(listaFilme);

        //Percorrer a lista e imprimindo o nome do titulo,
        // toda vez que percorrer a lista
        for (Titulo titulo : listaFilme){
            System.out.println(titulo.getNome());
        }


        List<String> listaArrayList = new ArrayList<>();
        listaArrayList.add("Elemento 1");
        listaArrayList.add("Elemento 2");

        List<String> listaLinkedList = new LinkedList<>();
        listaLinkedList.add("Elemento A");
        listaLinkedList.add("Elemento B");

        System.out.println("ArrayList: " + listaArrayList);
        System.out.println("LinkedList: " + listaLinkedList);

        List<String> listaPolimorfica;

        listaPolimorfica = new ArrayList<>();
        listaPolimorfica.add("Elemento 1");
        listaPolimorfica.add("Elemento 2");
        System.out.println("ArrayList: " + listaPolimorfica);

        listaPolimorfica = new LinkedList<>();
        listaPolimorfica.add("Elemento A");
        listaPolimorfica.add("Elemento B");
        System.out.println("LinkedList: " + listaPolimorfica);
    }
}



