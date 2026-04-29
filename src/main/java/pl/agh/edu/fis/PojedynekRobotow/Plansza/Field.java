package pl.agh.edu.fis.PojedynekRobotow.Plansza;

public interface Field extends Comparable<Field> {
    @Override
    public int compareTo(Field other);

    @Override
    public String toString();

    @Override
    public boolean equals(Object other);
}
