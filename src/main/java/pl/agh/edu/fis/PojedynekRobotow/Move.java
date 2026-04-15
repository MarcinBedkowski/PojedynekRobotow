package pl.agh.edu.fis.PojedynekRobotow;

public class Move {
    private Player player;
    private Field start;
    private Field end;
    private Piece pieceOnStart;
    public Move(Player player, Field start, Field end){
        this.player=player;
        this.start=start;
        this.end=end;
        this.pieceOnStart=start.getPiece();
    }
    public Field getStart(){
        return this.start;
    }
    public Field getEnd(){
        return this.end;
    }
    @Override
    public String toString(){
        return "Ruch gracza "+player+" z ("+getStart().getX()+","+getStart().getY()+") do ("+getEnd().getX()+","+getEnd().getY()+")";
    }

}
