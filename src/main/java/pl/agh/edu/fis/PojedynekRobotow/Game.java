package pl.agh.edu.fis.PojedynekRobotow;

import java.util.Iterator;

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
            if(startPiece.isPlayer1()&&move.getEnd().getY()==0&&cantBeKilled(startPiece.isPlayer1(),move.getEnd().getX(),move.getEnd().getY()))this.setShouldEnd();
            if(!startPiece.isPlayer1()&&move.getEnd().getY()==3&&cantBeKilled(startPiece.isPlayer1(),move.getEnd().getX(),move.getEnd().getY()))this.setShouldEnd();
        }
        if(startPiece instanceof BlueRobot){
            if((startPiece.isPlayer1()&&move.getEnd().getY()==0)||(!startPiece.isPlayer1()&&move.getEnd().getY()==3))startPiece=new EvolvedBlueRobot((BlueRobot)startPiece);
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
    public boolean returnPiece(Player player, int pieceindex, int endx, int endy){
        if(player.getKilledPieces().size()<pieceindex)return false;
        if(board.getField(endx,endy).getPiece()!=null)return false;
        board.getField(endx,endy).setPiece(player.getKilledPieces().get(pieceindex));
        player.getKilledPieces().remove(pieceindex);
        if(this.turn==players[0])this.turn=players[1];
        else this.turn=players[0];
        return true;
    }
    private boolean cantBeKilled(boolean player1, int x, int y){
        for(int i=-1;i<=1;i++){
            for(int j=-1;j<=1;j++){
                if(!Board.outOfBounds(x+i,y+j)){
                    if(this.board.getField(x+i, y+j).getPiece() != null && this.board.getField(x+i, y+j).getPiece().isPlayer1() != player1 && this.board.getField(x+i, y+j).getPiece().canMove(this.board, this.board.getField(x+i, y+j), this.board.getField(x, y))){
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
