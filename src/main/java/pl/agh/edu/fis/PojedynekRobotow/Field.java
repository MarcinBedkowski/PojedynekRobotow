package pl.agh.edu.fis.PojedynekRobotow;

public class Field {
    private Piece piece;
    private int x;
    private int y;
    private char symbol;
    public Field(int x, int y, Piece piece){
        this.setPiece(piece);
        this.setX(x);
        this.setY(y);
        if(this.piece!=null){
            this.setSymbol(this.piece.getSign());
        }else{
            this.setSymbol('O');
        }
    }
    public Piece getPiece(){
        return this.piece;
    }
    public void setPiece(Piece piece){
        this.piece=piece;
        if(piece!=null) {
            this.setSymbol(piece.getSign());
        } else{
            this.setSymbol('0');
        }
    }
    public int getX(){
        return this.x;
    }
    public void setX(int x){
        this.x=x;
    }
    public int getY(){
        return this.y;
    }
    public void setY(int y){
        this.y=y;
    }
    public char getSymbol(){
        return this.symbol;
    }
    public void setSymbol(char symbol){
        this.symbol=symbol;
    }
}
