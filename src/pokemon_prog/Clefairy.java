package pokemon_prog;

import javax.swing.ImageIcon;

public class Clefairy extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Clefairy() {
		super("Clefairy", 70, "Fairy", new ImageIcon("assets/clefairy.png"), "Fast", 113, 45, 48, 150);
	}

	public String[] getMove1Data(int level) {
		String name = "Pound";
		String desc = "Clefairy strikes the target with a firm slap.";
		String power = "40";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Growl";
		String desc = "Clefairy growls at the target, lowering its Attack.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Disarming Voice";
		String desc = "Clefairy releases a charming sound wave that damages the target.";
		String power = "40";
		int minLevel = 4;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Sing";
		String desc = "Clefairy sings a soothing song that puts the target to sleep.";
		String power = null;
		int minLevel = 7;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Fairy Wind";
		String desc = "Clefairy sends a magical gust of wind at the target.";
		String power = "40";
		int minLevel = 12;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Dazzling Gleam";
		String desc = "Clefairy flashes a bright burst of fairy energy at the target.";
		String power = "80";
		int minLevel = 16;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Baby-Doll Eyes";
		String desc = "Clefairy gives the target an endearing look, lowering its Attack.";
		String power = null;
		int minLevel = 22;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Moonblast";
		String desc = "Clefairy strikes the target with a powerful blast of moonlight.";
		String power = "95";
		int minLevel = 30;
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
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		return new String[] {null, "sleep", null, null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		return new String[] {null, null, "-1", null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 95, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

}
