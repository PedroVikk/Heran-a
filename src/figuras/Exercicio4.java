package figuras;

abstract class FiguraGeometrica {
    public abstract double calcularArea();
    public abstract double calcularPerimetro();
}

class Circulo extends FiguraGeometrica {
    double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(raio, 2);
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * raio;
    }
}

class Retangulo extends FiguraGeometrica {
    double largura, altura;

    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return largura * altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (largura + altura);
    }
}

class Triangulo extends FiguraGeometrica {
    double base, altura, lado1, lado2, lado3;

    public Triangulo(double base, double altura, double lado1, double lado2, double lado3) {
        this.base = base;
        this.altura = altura;
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }
}

public class Exercicio4 {
    public static void executar() {
        System.out.println("\n=== Exercício 4: Figuras Geométricas ===");

        Circulo c = new Circulo(5);
        Retangulo r = new Retangulo(4, 6);
        Triangulo t = new Triangulo(6, 4, 3, 4, 5);

        System.out.printf("Círculo -> Área: %.2f | Perímetro: %.2f\n", c.calcularArea(), c.calcularPerimetro());
        System.out.printf("Retângulo -> Área: %.2f | Perímetro: %.2f\n", r.calcularArea(), r.calcularPerimetro());
        System.out.printf("Triângulo -> Área: %.2f | Perímetro: %.2f\n", t.calcularArea(), t.calcularPerimetro());
    }
}
