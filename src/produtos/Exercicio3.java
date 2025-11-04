package produtos;

class Produto {
    String nome;
    double preco;
    String codigoBarras;

    public Produto(String nome, double preco, String codigoBarras) {
        this.nome = nome;
        this.preco = preco;
        this.codigoBarras = codigoBarras;
    }

    public void exibirDetalhes() {
        System.out.printf("Produto: %s | Preço: R$%.2f | Código: %s\n", nome, preco, codigoBarras);
    }
}

class Eletronico extends Produto {
    String marca;
    int voltagem;

    public Eletronico(String nome, double preco, String codigoBarras, String marca, int voltagem) {
        super(nome, preco, codigoBarras);
        this.marca = marca;
        this.voltagem = voltagem;
    }

    @Override
    public void exibirDetalhes() {
        System.out.printf("Eletrônico: %s | Marca: %s | Voltagem: %dV | Preço: R$%.2f\n", nome, marca, voltagem, preco);
    }
}

class Livro extends Produto {
    String autor;
    String isbn;

    public Livro(String nome, double preco, String codigoBarras, String autor, String isbn) {
        super(nome, preco, codigoBarras);
        this.autor = autor;
        this.isbn = isbn;
    }

    @Override
    public void exibirDetalhes() {
        System.out.printf("Livro: %s | Autor: %s | ISBN: %s | Preço: R$%.2f\n", nome, autor, isbn, preco);
    }
}

class Roupa extends Produto {
    String tamanho;
    String material;

    public Roupa(String nome, double preco, String codigoBarras, String tamanho, String material) {
        super(nome, preco, codigoBarras);
        this.tamanho = tamanho;
        this.material = material;
    }

    @Override
    public void exibirDetalhes() {
        System.out.printf("Roupa: %s | Tamanho: %s | Material: %s | Preço: R$%.2f\n", nome, tamanho, material, preco);
    }
}

public class Exercicio3 {
    public static void executar() {
        System.out.println("\n=== Exercício 3: Sistema de Produtos ===");

        Eletronico e = new Eletronico("Smartphone", 2500, "12345", "Samsung", 110);
        Livro l = new Livro("O Hobbit", 45.90, "67890", "J.R.R. Tolkien", "978-84");
        Roupa r = new Roupa("Camiseta", 59.90, "55555", "M", "Algodão");

        e.exibirDetalhes();
        l.exibirDetalhes();
        r.exibirDetalhes();
    }
}
