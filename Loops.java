public class Loops {

    public static void main(String[] args) {
        System.out.println("for loop");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("While loop");
        int j = 1;
        while (j <= 3) {
            System.out.print(j + " ");
            j++;
        }
        System.out.println();

        System.out.println("do while");
        int a = 1;
        do {
            System.out.println("value : " + a);
            a++;
        } while (a <= 5);
    }
}
