void main() {
    Board board=new Board();
    board.displayBoard();
    Move move1=new Move(new Player(true,true),board.getField(0,0),board.getField(0,1));
    move1.make();
    System.out.println();
    board.displayBoard();
}
