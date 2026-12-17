public class NumberCalculator {

    private int number1;
    private int number2;

    public NumberCalculator(int a, int b) {
        number1 = a;
        number2 = b; // + Leerzeichen um "=" herum
    }

    public static void main(String[] args) { // "{" am Ende der Zeile statt am Anfang der nächsten
        int a = 5; // + Leerzeichen um "=" herum
        int b = 10; // + camelCase
        int sumOfNumbers = a + b; // + camelCase; + Leerzeichen um "=" herum
        System.out.println("Summe: " + sumOfNumbers);

        NumberCalculator calculator = new NumberCalculator(15, 20);
        calculator.calculateSum();
    }

    public void calculateSum() { // "{" am Ende der Zeile statt am Anfang der nächsten
        int result = number1 + number2; // + Leerzeichen um "=" herum
        System.out.println("Result: " + result); // + Leerzeichen um "+" herum
    }
}