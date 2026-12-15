package pokemon_prog;

import javax.swing.ImageIcon;

public class Dratini extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Dratini() {
		super("Dratini", 41, "Dragon", new ImageIcon("assets/dratini.png"), "Slow", 60, 64, 45, 45);
	}

	public String[] getMove1Data(int level) {
		String name = "Wrap";
		String desc = "Dratini coils around the target and squeezes it.";
		String power = "15";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Leer";
		String desc = "Dratini glares at the target, lowering its Defense.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Twister";
		String desc = "Dratini sends a small tornado crashing into the target.";
		String power = "40";
		int minLevel = 5;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Dragon Breath";
		String desc = "Dratini blasts the target with draconic energy. It may cause paralysis.";
		String power = "60";
		int minLevel = 10;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Slam";
		String desc = "Dratini slams the target with its tail.";
		String power = "80";
		int minLevel = 15;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Dragon Claw";
		String desc = "Dratini slashes the target with sharp claws.";
		String power = "80";
		int minLevel = 20;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Dragon Pulse";
		String desc = "Dratini fires a powerful wave of draconic energy.";
		String power = "85";
		int minLevel = 27;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Dragon Rush";
		String desc = "Dratini charges into the target with overwhelming force.";
		String power = "100";
		int minLevel = 35;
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
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		String status = between(1, 100) <= 30 ? "paralysis" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 85, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 100, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

}
