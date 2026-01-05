public class Main {
    public static void main(String[] args) {
        /*
        Приведенный ниже код работать не будет, так как возникает исключение
        ArithmeticException, сигнализирующее о недопустимости деления на 0.
        Один из вариантов - выбросить исключение при написании divide и использовать
        try-catch в Main
         */
        try {
            Calculator calc = Calculator.instance.get();
            int a = calc.plus.apply(1, 2);
            int b = calc.minus.apply(1, 1);
            int c = calc.divide.apply(a, b);
            System.out.println(c);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}