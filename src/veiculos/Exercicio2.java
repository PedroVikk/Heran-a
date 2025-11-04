package veiculos;

class Veiculo {
    String marca;
    String modelo;
    int ano;
    double precoDiaria;

    public Veiculo(String marca, String modelo, int ano, double precoDiaria) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.precoDiaria = precoDiaria;
    }

    public double calcularCustoLocacao(int dias) {
        return dias * precoDiaria;
    }
}

class Carro extends Veiculo {
    int numeroPortas;
    String tipoCombustivel;

    public Carro(String marca, String modelo, int ano, double precoDiaria, int numeroPortas, String tipoCombustivel) {
        super(marca, modelo, ano, precoDiaria);
        this.numeroPortas = numeroPortas;
        this.tipoCombustivel = tipoCombustivel;
    }
}

class Moto extends Veiculo {
    int cilindrada;
    String tipoPartida;

    public Moto(String marca, String modelo, int ano, double precoDiaria, int cilindrada, String tipoPartida) {
        super(marca, modelo, ano, precoDiaria);
        this.cilindrada = cilindrada;
        this.tipoPartida = tipoPartida;
    }
}

public class Exercicio2 {
    public static void executar() {
        System.out.println("\n=== Exercício 2: Sistema de Veículos ===");

        Carro c = new Carro("Toyota", "Corolla", 2020, 200, 4, "Gasolina");
        Moto m = new Moto("Honda", "CG 160", 2022, 120, 160, "Elétrica");

        System.out.printf("Carro: %s - 5 dias = R$%.2f\n", c.modelo, c.calcularCustoLocacao(5));
        System.out.printf("Moto: %s - 5 dias = R$%.2f\n", m.modelo, m.calcularCustoLocacao(5));
    }
}
