public class BreakContinue {
    public static void main(String[] args) {
        System.out.println("break");
        for (int i = 1; i <= 5; i++) {
            if (i == 3)
                break; // stop loop
            System.out.println(i);
        }
        System.out.println();
        System.out.println("Continue");
        for (int j = 1; j <= 5; j++) {
            if (j == 3)
                continue;
            System.out.println(j);
        }
    }
}
