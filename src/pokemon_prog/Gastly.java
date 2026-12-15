package pokemon_prog;

import javax.swing.ImageIcon;

public class Gastly extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Gastly() {
		super("Gastly", 30, "Ghost", new ImageIcon("assets/gastly.jpg"), "Medium Slow", 62, 35, 30, 190);
	}

	public String[] getMove1Data(int level) {
		String name = "Lick";
		String desc = "Gastly lashes the target with its tongue. It may cause paralysis.";
		String power = "30";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Hypnosis";
		String desc = "Gastly uses a hypnotic suggestion to put the target to sleep.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Spite";
		String desc = "Gastly glares at the target, lowering its Attack.";
		String power = null;
		int minLevel = 5;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Shadow Claw";
		String desc = "Gastly slashes the target with a shadowy claw.";
		String power = "70";
		int minLevel = 8;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Will-O-Wisp";
		String desc = "Gastly surrounds the target with ghostly flames, causing a burn.";
		String power = null;
		int minLevel = 12;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Ominous Wind";
		String desc = "Gastly blasts the target with a chilling ghostly wind.";
		String power = "60";
		int minLevel = 16;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Shadow Ball";
		String desc = "Gastly hurls a ball of shadow energy at the target.";
		String power = "80";
		int minLevel = 22;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Hex";
		String desc = "Gastly attacks the target with a haunting burst of ghostly energy.";
		String power = "65";
		int minLevel = 30;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] doMove1(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 30, opposedDefense);
		String status = between(1, 100) <= 30 ? "paralysis" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove2(String defendingType, int opposedDefense) {
		return new String[] {null, "sleep", null, null};
	}

	public String[] doMove3(String defendingType, int opposedDefense) {
		return new String[] {null, null, "-1", null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 70, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		return new String[] {null, "burn", null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 65, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

}
