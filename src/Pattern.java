public class Pattern {
    public static void main(String[] args) {
        int odd = 1, even = 2;

        for (int i = 1; i <= 4; i++) {
            int count = 2 * i - 1;

            for (int j = 1; j <= count; j++) {
                if (i % 2 != 0) {
                    System.out.print(odd + " ");
                    odd += 2;
                } else {
                    System.out.print(even + " ");
                    even += 2;
                }
            }
            System.out.println();
        }
    }
}
