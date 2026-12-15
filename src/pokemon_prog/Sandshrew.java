package pokemon_prog;

import javax.swing.ImageIcon;

public class Sandshrew extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Sandshrew() {
		super("Sandshrew", 50, "Ground", new ImageIcon("assets/sandshrew.png"), "Medium Fast", 60, 75, 85, 255);
	}

	public String[] getMove1Data(int level) {
		String name = "Scratch";
		String desc = "Sandshrew rakes the target with its claws.";
		String power = "40";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Tail Whip";
		String desc = "Sandshrew wags its tail, lowering the target's Defense.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Mud-Slap";
		String desc = "Sandshrew throws mud at the target, dealing damage.";
		String power = "20";
		int minLevel = 3;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Dig";
		String desc = "Sandshrew burrows underground and strikes the target.";
		String power = "80";
		int minLevel = 8;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Swift";
		String desc = "Sandshrew fires star-shaped rays at the target.";
		String power = "60";
		int minLevel = 12;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Slash";
		String desc = "Sandshrew slashes the target with its claws.";
		String power = "70";
		int minLevel = 17;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Earth Power";
		String desc = "Sandshrew blasts the target with force from the ground.";
		String power = "90";
		int minLevel = 24;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Earthquake";
		String desc = "Sandshrew shakes the ground beneath the target.";
		String power = "100";
		int minLevel = 35;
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
		return new String[] {null, null, null, "-1"};
	}

	public String[] doMove3(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 20, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 70, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 90, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 100, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

}
