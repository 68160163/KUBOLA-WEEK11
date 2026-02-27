public class ThreeDiceNotOOP {

    public static void main(String[] args) {

        int d1, d2, d3;

        d1 = (int)(Math.random() * 6) + 1;
        d2 = (int)(Math.random() * 6) + 1;
        d3 = (int)(Math.random() * 6) + 1;

        System.out.println(d1 + " " + d2 + " " + d3);

        // เงื่อนไขชนะ
        if ((d1 == d2 && d2 == d3) ||
                (d1 % 2 == 1 && d2 % 2 == 1 && d3 % 2 == 1) ||
                (d1 % 2 == 0 && d2 % 2 == 0 && d3 % 2 == 0)) {

            System.out.println("You win.");

        } else {

            System.out.println("You lose.");
        }
    }
}