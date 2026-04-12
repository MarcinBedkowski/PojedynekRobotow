public class Move {
    private Player player;
    private Field start;
    private Field end;
    public Move(Player player, Field start, Field end){
        this.player=player;
        this.start=start;
        this.end=end;
    }
    public Field getStart(){
        return this.start;
    }
    public Field getEnd(){
        return this.end;
    }
    public void make(){
        this.end.setPiece(this.start.getPiece());
        this.start.setPiece(null);
    }


}
