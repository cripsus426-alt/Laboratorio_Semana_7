public class AreasDespues {

    private static final double PI = 3.1416;

    public static double calcularAreaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static double calcularAreaCirculo(double radio) {
        return PI * radio * radio;
    }

    public static void main(String[] args) {

        double areaRectangulo = calcularAreaRectangulo(6, 4);
        double areaCirculo = calcularAreaCirculo(3);

        System.out.println("Area rectangulo: " + areaRectangulo);
        System.out.println("Area circulo: " + areaCirculo);
    }
}
