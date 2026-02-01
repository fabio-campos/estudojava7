package Stock;

import java.util.Scanner;

public class Product {
    public String nome;
    public double preco;
    public int quantidade;

    public void enterStock (int quantidade){
        this.quantidade += quantidade;
}
    public void outStock (int quantidade){
        this.quantidade -= quantidade;
    }

    public double valueStock (){
        return quantidade * preco;
    }

    public String toString(){
        return nome + ", $ " + String.format("%.2f", preco) + ", " + quantidade + " unidades, Total: $ " + String.format("%.2f", valueStock());
    }

    }

