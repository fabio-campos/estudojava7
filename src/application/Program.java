package application;

import Stock.Product;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[]ar){

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Product product1 = new Product();

        System.out.printf("Por favor digite o nome do produto que você deseja inserir no estoque: ");
        product1.nome = sc.nextLine();

        System.out.printf("Agora insira o valor do produto: ");
        product1.preco = sc.nextDouble();

        System.out.printf("Insira a quantidade inicial que deseja alocar no estoque: ");
        product1.quantidade = sc.nextInt();

        System.out.println(product1);

        System.out.printf("Digite a quantidade para dar entrada no estoque: ");

        product1.enterStock(sc.nextInt());

        System.out.printf("Dados atualizados: ", product1);

        System.out.printf("Digite a quantidade para dar saida no estoque: ");
        product1.outStock(sc.nextInt());

        System.out.print("Dados atualizados: " + product1);



        sc.close();
    }
}
