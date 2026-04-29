
class Rock extends Piece {


    boolean isValidMove(Position newPosition) {


        if (!super.isValidMove(newPosition)) {
            return false;
        }


        if (newPosition.column == this.column || newPosition.row == this.row) {
            return true;
        } else {
            return false;
        }
    }
}