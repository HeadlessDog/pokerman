package pokemon_prog;

import javax.swing.ImageIcon;

public class Ekans extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Ekans() {
		super("Ekans", 35, "Poison", new ImageIcon("assets/ekans.jpg"), "Medium Fast", 58, 60, 44, 255);
	}

	public String[] getMove1Data(int level) {
		String name = "Wrap";
		String desc = "Ekans coils around the target and squeezes it.";
		String power = "15";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Leer";
		String desc = "Ekans glares at the target, lowering its Defense.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Poison Sting";
		String desc = "Ekans jabs the target with a poisonous barb. It may cause poison.";
		String power = "15";
		int minLevel = 4;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Bite";
		String desc = "Ekans bites the target with its sharp teeth.";
		String power = "60";
		int minLevel = 9;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Glare";
		String desc = "Ekans fixes the target with a frightening stare, causing paralysis.";
		String power = null;
		int minLevel = 12;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Screech";
		String desc = "Ekans lets out a harsh screech, sharply lowering the target's Defense.";
		String power = null;
		int minLevel = 17;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Acid";
		String desc = "Ekans sprays the target with corrosive acid.";
		String power = "40";
		int minLevel = 22;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Poison Fang";
		String desc = "Ekans bites the target with toxic fangs. It may cause poison.";
		String power = "50";
		int minLevel = 30;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] doMove1(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 15, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove2(String defendingType, int opposedDefense) {
		return new String[] {null, null, null, "-1"};
	}

	public String[] doMove3(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 15, opposedDefense);
		String status = between(1, 100) <= 30 ? "poison" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		return new String[] {null, "paralysis", null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		return new String[] {null, null, null, "-2"};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 50, opposedDefense);
		String status = between(1, 100) <= 50 ? "poison" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

}
