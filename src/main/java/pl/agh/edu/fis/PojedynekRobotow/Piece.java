package pl.agh.edu.fis.PojedynekRobotow;

public abstract class Piece {
    private boolean player1;
    private boolean alive;
    private char sign;
    public Piece(boolean player1){
        this.setPlayer1(player1);
        this.setAlive(true);
        this.setSign('X');
    }
    public void setPlayer1(boolean player1){
        this.player1=player1;
    }
    public void setAlive(boolean alive){
        this.alive=alive;
    }
    public boolean isPlayer1(){
        return this.player1;
    }
    public boolean isAlive(){
        return this.alive;
    }
    public abstract boolean canMove(Board board, Field start, Field end);
    public void setSign(char sign){
        this.sign=sign;
    }
    public char getSign(){
        return this.sign;
    }
    public void changePlayer(){
        this.setPlayer1(!this.isPlayer1());
    }
    @Override
    public String toString(){
        return "pion zbijany";
    }
}
