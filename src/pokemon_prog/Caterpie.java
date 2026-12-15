package pokemon_prog;

import javax.swing.ImageIcon;

public class Caterpie extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Caterpie() {
		super("Caterpie", 45, "Bug", new ImageIcon("assets/caterpie.jpg"), "Medium Fast", 39, 30, 35, 255);
	}

	public String[] getMove1Data(int level) {
		String name = "Tackle";
		String desc = "Caterpie charges into the target.";
		String power = "40";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "String Shot";
		String desc = "Caterpie covers the target in sticky silk, lowering its Attack.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Bug Bite";
		String desc = "Caterpie bites the target.";
		String power = "60";
		int minLevel = 7;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Struggle Bug";
		String desc = "Caterpie strikes the target with bug energy and lowers its Attack.";
		String power = "50";
		int minLevel = 10;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Silver Wind";
		String desc = "Caterpie blasts the target with a shimmering gust of scales.";
		String power = "60";
		int minLevel = 13;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Signal Beam";
		String desc = "Caterpie fires a focused beam of bug energy at the target.";
		String power = "75";
		int minLevel = 16;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "X-Scissor";
		String desc = "Caterpie cuts the target with crossed slashes.";
		String power = "80";
		int minLevel = 20;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Bug Buzz";
		String desc = "Caterpie releases a powerful vibrating wave that damages the target.";
		String power = "90";
		int minLevel = 25;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] doMove1(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove2(String defendingType, int opposedDefense) {
		return new String[] {null, null, "-1", null};
	}

	public String[] doMove3(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 50, opposedDefense);
		return new String[] {Integer.toString(damage), null, "-1", null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 75, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 90, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

}
