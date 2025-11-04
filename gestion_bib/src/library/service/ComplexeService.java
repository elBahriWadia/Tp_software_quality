package library.service;

public class ComplexeService {

    public void complexMethodExample(int n) {
        for (int i = 0; i < n; i++) {
            printNumberCategory(i);
        }
    }

    private void printNumberCategory(int number) {
        if (isEven(number)) {
            System.out.println(number + " is even");
        } else if (isDivisibleBy3(number)) {
            System.out.println(number + " divisible by 3");
        } else {
            System.out.println(number + " something else");
        }
    }

    private boolean isEven(int n) { return n % 2 == 0; }
    private boolean isDivisibleBy3(int n) { return n % 3 == 0; }

}
