package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import java.util.TreeSet;

public class KilledField implements Field {
	private static TreeSet<KilledField> knownKilledFields = new TreeSet<>();
	private final char pieceSign;
	private final int pieceId;

	public static KilledField of(char pieceSign, int pieceId) {
		for(KilledField killedField : knownKilledFields) {
			if(killedField.pieceSign == pieceSign && killedField.pieceId == pieceId) {
				return killedField;
			}
		}

		KilledField newKilledField = new KilledField(pieceSign, pieceId);
		knownKilledFields.add(newKilledField);
		return newKilledField;
	}

	private KilledField(char pieceSign, int pieceId){
		this.pieceSign = pieceSign;
		this.pieceId = pieceId;
	}

	public char getPieceSign() {return pieceSign;}
	public int getPieceId() {return pieceId;}

	@Override
	public String toString(){
		return "<" + pieceSign  + ", " + pieceId + ">";
	}

	@Override
	public boolean equals(Object other){
		if(other == null) return false;
		if(other instanceof KilledField killedField) return (this.pieceSign == killedField.pieceSign && this.pieceId == killedField.pieceId);
		else return false;
	}

	@Override
	public int compareTo(Field other){
		if (other == null) throw new NullPointerException();

		if(this == other){
			return 0;
		} else if (other instanceof  KilledField killedField){
			if(this.pieceSign == killedField.pieceSign){
				return Integer.compare(this.pieceId, killedField.pieceId);
			} else {
				return Character.compare(this.pieceSign, killedField.pieceSign);
			}
		} else if (other instanceof BoardField boardField){
			return -1;
		} else {
			throw new RuntimeException("Nieznany rodzaj pola.");
		}
	}
}
