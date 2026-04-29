public class Main {
    public static void main(String[] args) {
        Rock maTour = new Rock();
        maTour.row = 0;
        maTour.column = 0;

        Position p1 = new Position(5, 0);
        Position p2 = new Position(3, 2);

        System.out.println("Test 1 : " + maTour.isValidMove(p1));
        System.out.println("Test 2 : " + maTour.isValidMove(p2));
    }
}