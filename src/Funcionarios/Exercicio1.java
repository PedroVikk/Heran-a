package funcionarios;

class Funcionario {
    String nome;
    String cpf;
    double salarioBase;

    public Funcionario(String nome, String cpf, double salarioBase) {
        this.nome = nome;
        this.cpf = cpf;
        this.salarioBase = salarioBase;
    }

    public double calcularSalarioTotal() {
        return salarioBase;
    }
}

class Gerente extends Funcionario {
    String departamento;
    double bonificacaoPercentual;

    public Gerente(String nome, String cpf, double salarioBase, String departamento, double bonificacaoPercentual) {
        super(nome, cpf, salarioBase);
        this.departamento = departamento;
        this.bonificacaoPercentual = bonificacaoPercentual;
    }

    @Override
    public double calcularSalarioTotal() {
        return salarioBase + (salarioBase * bonificacaoPercentual / 100);
    }
}

class Desenvolvedor extends Funcionario {
    String linguagemPrincipal;
    double bonusPorProjeto;

    public Desenvolvedor(String nome, String cpf, double salarioBase, String linguagemPrincipal, double bonusPorProjeto) {
        super(nome, cpf, salarioBase);
        this.linguagemPrincipal = linguagemPrincipal;
        this.bonusPorProjeto = bonusPorProjeto;
    }

    @Override
    public double calcularSalarioTotal() {
        return salarioBase + bonusPorProjeto;
    }
}

public class Exercicio1 {
    public static void executar() {
        System.out.println("\n=== Exercício 1: Sistema de Funcionários ===");

        Funcionario f = new Funcionario("Ana", "111.222.333-44", 3000);
        Gerente g = new Gerente("Carlos", "555.666.777-88", 5000, "TI", 20);
        Desenvolvedor d = new Desenvolvedor("Pedro", "999.000.111-22", 4000, "Java", 800);

        System.out.printf("Funcionário: %s - Salário Total: R$%.2f\n", f.nome, f.calcularSalarioTotal());
        System.out.printf("Gerente: %s - Salário Total: R$%.2f\n", g.nome, g.calcularSalarioTotal());
        System.out.printf("Desenvolvedor: %s - Salário Total: R$%.2f\n", d.nome, d.calcularSalarioTotal());
    }
}
