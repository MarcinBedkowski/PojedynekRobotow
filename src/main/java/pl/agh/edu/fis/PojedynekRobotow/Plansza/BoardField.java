package pl.agh.edu.fis.PojedynekRobotow.Plansza;

public class BoardField implements Field {
    private final int x;
    private final int y;

    public BoardField(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX() {return x;};
    public int getY() {return y;};

    @Override
    public String toString(){
        return "<" + x  + ", " + y + ">";
    }

    public boolean equals(Object other){
        if(other == null) return false;
        if(other instanceof BoardField boardField) return (this.x == boardField.x && this.y == boardField.y);
        else return false;
    }

    @Override
    public int compareTo(Field other){
        if(other == null) throw new NullPointerException();

        if(this == other) {
            return 0;
        } else if (other instanceof BoardField bField) {
            if(this.getX() > bField.getX()){
                return 1;
            } else if (this.getX() < bField.getX()) {
                return -1;
            } else {
                if (this.getY() > bField.getY()) {
                    return 1;
                } else if (this.getY() < bField.getY()) {
                    return -1;
                } else {
                    return 0;
                }
            }
        } else if (other instanceof KilledField kField){
            if(kField.isSide1()){
                return -1;
            } else {
                return 1;
            }
        } else {
            throw new RuntimeException();
        }
    }
}
