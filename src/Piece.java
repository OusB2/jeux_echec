public class Piece {
    int row;
    int column;

    // Méthode de base pour vérifier si on est sur le plateau
    boolean isValidMove(Position newPosition) {
        if (newPosition.row >= 0 && newPosition.row <= 7
                && newPosition.column >= 0 && newPosition.column <= 7) {
            return true;
        } else {
            return false;
        }
    }
}