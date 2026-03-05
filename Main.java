public class Main {

    public void logic (int num) {
        System.out.print(num);
        if (num % 3 == 0 && num % 5 == 0) {
            System.out.print("fizzbuzz");
        }
        else if (num % 3 == 0) {
            System.out.print("fizz");
        }
        else if (num % 5 == 0) {
            System.out.print("buzz");
        }
    }

    public static void main(String[] args) {
        Main main = new Main();
        for (int i = 1; i <= 100; i++) {
            main.logic(i);
            System.out.println();
        }
    }
    
}
