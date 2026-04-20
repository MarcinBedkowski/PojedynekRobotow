package pl.agh.edu.fis.PojedynekRobotow;

public class Board {
    private Field[][] fields;
    public Board(){
        fields=new Field[3][4];
        this.freshBoard();
    }
    public Field getField(int x, int y){
        if(x<0||x>2||y<0||y>3){
            System.out.println("Indeksy: "+x+", "+y+" poza zakresem planszy");
        }
        return fields[x][y];
    }
    public void freshBoard(){
        fields[0][0]=new Field(0,0,new RedRobot(false));
        fields[1][0]=new Field(1,0,new YellowRobot(false));
        fields[2][0]=new Field(2,0,new GreenRobot(false));
        fields[1][1]=new Field(1,1,new BlueRobot(false));

        fields[0][1]=new Field(0,1,null);
        fields[2][1]=new Field(2,1,null);
        fields[0][2]=new Field(0,2,null);
        fields[2][2]=new Field(2,2,null);

        fields[0][3]=new Field(0,3,new GreenRobot(true));
        fields[1][3]=new Field(1,3,new YellowRobot(true));
        fields[2][3]=new Field(2,3,new RedRobot(true));
        fields[1][2]=new Field(1,2,new BlueRobot(true));
    }
    public void displayBoard(){
        for(int j=0;j<4;j++){
            System.out.print(" "+j+"  ");
            for(int i=0;i<3;i++){
                System.out.print(fields[i][j].getSymbol()+" ");
            }
            System.out.println();
        }
        System.out.print("y/x ");
        for(int i=0;i<3;i++){
            System.out.print(i+" ");
        }
        System.out.println();
    }
    static public boolean outOfBounds(int x, int y){
        return x < 0 || x > 2 || y < 0 || y > 3;
    }
}
