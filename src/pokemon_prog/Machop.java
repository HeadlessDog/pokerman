package pokemon_prog;

import javax.swing.ImageIcon;

public class Machop extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Machop() {
		super("Machop", 70, "Fighting", new ImageIcon("assets/machop.jpg"), "Medium Slow", 61, 80, 50, 180);
	}

	public String[] getMove1Data(int level) {
		String name = "Low Kick";
		String desc = "Machop strikes the target with a low kick.";
		String power = "50";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Leer";
		String desc = "Machop glares at the target, lowering its Defense.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Karate Chop";
		String desc = "Machop delivers a sharp karate chop to the target.";
		String power = "50";
		int minLevel = 6;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Rock Smash";
		String desc = "Machop smashes the target with a powerful blow.";
		String power = "40";
		int minLevel = 10;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Force Palm";
		String desc = "Machop strikes the target with an open palm. It may cause paralysis.";
		String power = "60";
		int minLevel = 14;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Brick Break";
		String desc = "Machop hits the target with a strong karate chop.";
		String power = "75";
		int minLevel = 19;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Cross Chop";
		String desc = "Machop attacks the target with a powerful crossed-arm strike.";
		String power = "100";
		int minLevel = 27;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Dynamic Punch";
		String desc = "Machop delivers a powerful punch to the target.";
		String power = "100";
		int minLevel = 37;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] doMove1(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 50, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove2(String defendingType, int opposedDefense) {
		return new String[] {null, null, null, "-1"};
	}

	public String[] doMove3(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 50, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		String status = between(1, 100) <= 30 ? "paralysis" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 75, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 100, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 100, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

}
