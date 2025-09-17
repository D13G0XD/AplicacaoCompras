import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int systemOn = 1;
        Scanner input = new Scanner(System.in);
        System.out.print("Insira o limite do cartão: ");
        double limiteCartao = input.nextDouble();
        List<Produto> list = new ArrayList<>();

        while (systemOn == 1) {
            System.out.print("Insira o produto que deseja comprar: ");
            String produto = input.next();

            System.out.print("Insira o valor do produto: ");
            double preco = input.nextDouble();

            if (preco <= limiteCartao) {
                limiteCartao -= preco;
                Produto produtos = new Produto(produto, preco);
                list.add(produtos);
                System.out.println("Compra realizada!\n");
                System.out.println("Digite 0 para sair ou 1 para continuar");
                systemOn = input.nextInt();

                if (systemOn == 0) {
                    System.out.println("***********************");
                    System.out.println("Compras realizadas:\n");
                    for (Produto products : list) {
                        System.out.println(products);
                    }
                    System.out.println("\n***********************");
                    System.out.println("Saldo do cartão: " + limiteCartao);

                }
            } else {
                System.out.println("O valor ultrapassa o limite do cartão!");
                systemOn = 0;



            }



        }




    }
}