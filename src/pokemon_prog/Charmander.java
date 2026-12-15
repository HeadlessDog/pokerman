package pokemon_prog;

import javax.swing.ImageIcon;

public class Charmander extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Charmander() {
		super("Charmander", 39, "Fire", new ImageIcon("assets/charmander.png"), "Medium Slow", 62, 52, 43, 45);
	}

	public String[] getMove1Data(int level) {
		String name = "Scratch";
		String desc = "Charmander rakes the target with its claws.";
		String power = "40";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Growl";
		String desc = "Charmander growls at the target, lowering its Attack.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Ember";
		String desc = "Charmander fires a small flame at the target. It may cause a burn.";
		String power = "40";
		int minLevel = 4;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Fire Fang";
		String desc = "Charmander bites the target with flaming fangs. It may cause a burn.";
		String power = "65";
		int minLevel = 8;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Flame Burst";
		String desc = "Charmander blasts the target with a burst of fire.";
		String power = "70";
		int minLevel = 14;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Slash";
		String desc = "Charmander slashes the target with its claws.";
		String power = "70";
		int minLevel = 20;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Flamethrower";
		String desc = "Charmander fires an intense stream of fire. It may cause a burn.";
		String power = "90";
		int minLevel = 28;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Fire Blast";
		String desc = "Charmander launches a fierce blast of fire. It may cause a burn.";
		String power = "110";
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
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		String status = between(1, 100) <= 10 ? "burn" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 65, opposedDefense);
		String status = between(1, 100) <= 10 ? "burn" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 70, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 70, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 90, opposedDefense);
		String status = between(1, 100) <= 10 ? "burn" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 110, opposedDefense);
		String status = between(1, 100) <= 10 ? "burn" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

}
