package pl.agh.edu.fis.PojedynekRobotow.Plansza;

public class KilledField implements Field {
    private final int index;
    private final boolean side1;

    public KilledField(boolean side1, int index){
        this.index = index;
        this.side1 = side1;
    }

    public int getIndex() {return index;}
    public boolean isSide1() {return side1;}
    @Override
    public String toString(){
        return "<" + side1  + ", " + index + ">";
    }

    @Override
    public boolean equals(Object other){
        if(other == null) return false;
        if(other instanceof KilledField killedField) return (this.side1 == killedField.side1 && this.index == killedField.index);
        else return false;
    }

    @Override
    public int compareTo(Field other){
        if (other == null) throw new NullPointerException();

        if(this == other){
            return 0;
        } else if (other instanceof  KilledField killedField){
            if(this.side1){
                if(killedField.side1){
                    return this.index - killedField.index;
                } else {
                    return 1;
                }
            } else {
                if(killedField.side1){
                    return -1;
                } else {
                    return this.index - killedField.index;
                }
            }
        } else if (other instanceof BoardField boardField){
            if(this.side1){
                return 1;
            } else {
                return -1;
            }
        } else {
            throw new RuntimeException();
        }
    }
}
