package pokemon_prog;

import javax.swing.ImageIcon;

public class Bulbasaur extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Bulbasaur() {
		super("Bulbasaur", 45, "Grass", new ImageIcon("assets/bulbasaur.png"), "Medium Slow", 64, 49, 49, 45);
	}

	public String[] getMove1Data(int level) {
		String name = "Tackle";
		String desc = "Bulbasaur charges into the target.";
		String power = "40";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Growl";
		String desc = "Bulbasaur growls at the target, lowering its Attack.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Vine Whip";
		String desc = "Bulbasaur strikes the target with slender vines.";
		String power = "45";
		int minLevel = 3;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Sleep Powder";
		String desc = "Bulbasaur scatters powder that puts the target to sleep.";
		String power = null;
		int minLevel = 7;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Razor Leaf";
		String desc = "Bulbasaur cuts the target with sharp leaves.";
		String power = "55";
		int minLevel = 12;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Poison Powder";
		String desc = "Bulbasaur scatters powder that poisons the target.";
		String power = null;
		int minLevel = 15;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Seed Bomb";
		String desc = "Bulbasaur strikes the target with hard seeds.";
		String power = "80";
		int minLevel = 24;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Solar Beam";
		String desc = "Bulbasaur fires a concentrated beam of sunlight at the target.";
		String power = "120";
		int minLevel = 40;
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
		int damage = (int)calculateOutgoingDamage(defendingType, 45, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		return new String[] {null, "sleep", null, null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 55, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		return new String[] {null, "poison", null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 120, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

}
