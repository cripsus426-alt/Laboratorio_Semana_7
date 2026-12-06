public class MainSolid {

    public static void main(String[] args) {

        Figura[] figuras = {
            new Rectangulo(6, 4),
            new Circulo(3),
            new Triangulo(8, 5)
        };

        CalculadoraAreas calculadora = new CalculadoraAreas();

        for (Figura figura : figuras) {
            System.out.printf("Area de %s: %.2f%n",
                figura.getClass().getSimpleName(),
                figura.calcularArea());
        }

        System.out.printf("Area total: %.2f%n",
            calculadora.sumarAreas(figuras));
    }
}