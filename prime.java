class prime {
    public static void main(String[] args) {
        int N = 45;

        System.out.println("All the Prime numbers within 1 and " + N + " are:");

        for (int x = 2; x <= N; x++) {
            int flg = 1;
            for (int y = 2; y <= x / 2; y++) {
                if (x % y == 0) {
                    flg = 0;
                    break;
                }
            }
            if (flg == 1)
                System.out.print(x + " ");
        }
    }
}
