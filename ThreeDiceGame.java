public class ThreeDiceGame {

    private Dice[] dice;
    private int size = 3;

    public ThreeDiceGame() {
        dice = new Dice[size];
        for (int i = 0; i < size; i++) {
            dice[i] = new Dice();
        }
    }

    public void play() {
        for (int i = 0; i < size; i++) {
            dice[i].roll();
        }
    }

    public void showDice() {
        for (int i = 0; i < size; i++) {
            System.out.print(dice[i].getValue() + " ");
        }
        System.out.println();
    }

    public void showResult() {

        int v1 = dice[0].getValue();
        int v2 = dice[1].getValue();
        int v3 = dice[2].getValue();

        boolean allSame = (v1 == v2 && v2 == v3);
        boolean allOdd  = (v1 % 2 == 1 && v2 % 2 == 1 && v3 % 2 == 1);
        boolean allEven = (v1 % 2 == 0 && v2 % 2 == 0 && v3 % 2 == 0);

        if (allSame || allOdd || allEven)
            System.out.println("You win.");
        else
            System.out.println("You lose.");
    }
}