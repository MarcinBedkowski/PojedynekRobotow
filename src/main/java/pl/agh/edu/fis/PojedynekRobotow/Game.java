package pl.agh.edu.fis.PojedynekRobotow;

public class Game {
    private Player[] players;
    private Board board;
    private Player turn;
    private boolean shouldEnd;


    public void startGame(Player player1, Player player2){
        this.players=new Player[2];
        this.players[0]=player1;
        this.players[1]=player2;
        this.board=new Board();
        this.turn=players[0];
        this.shouldEnd=false;
    }

    public Board getBoard(){
        return this.board;
    }

    public boolean playerMove(Player player, int startx, int starty, int endx, int endy){
        Field startField=board.getField(startx,starty);
        Field endField=board.getField(endx,endy);
        Move move=new Move(player,startField,endField);
        return this.makeMove(player, move);
    }
    public boolean makeMove(Player player, Move move){
        System.out.println("wykonuje ruch "+move);
        Piece startPiece=move.getStart().getPiece();
        if(startPiece==null)return false;
        if(player.isSide1()!=startPiece.isPlayer1())return false;
        if(!startPiece.canMove(board,move.getStart(),move.getEnd()))return false;
        Piece endPiece=move.getEnd().getPiece();
        if(endPiece!=null){
            if(startPiece.isPlayer1()== endPiece.isPlayer1())return false;
            else{
                System.out.println(endPiece);
                player.killPiece(endPiece);
            }
        }
        if(endPiece instanceof YellowRobot)this.setShouldEnd();
        if(startPiece instanceof YellowRobot){
            if(startPiece.isPlayer1()&&move.getEnd().getY()==0)this.setShouldEnd();
            if(!startPiece.isPlayer1()&&move.getEnd().getY()==3)this.setShouldEnd();
        }
        move.getEnd().setPiece(startPiece);
        move.getStart().setPiece(null);
        if(this.turn==players[0])this.turn=players[1];
        else this.turn=players[0];
        return true;
    }
    public void setShouldEnd(){
        this.shouldEnd=true;
    }
    public boolean getShouldEnd(){
        return this.shouldEnd;
    }
    public Player getTurn(){
        return this.turn;
    }

}
