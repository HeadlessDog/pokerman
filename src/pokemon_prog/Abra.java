package pokemon_prog;

import javax.swing.ImageIcon;

public class Abra extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Abra() {
		super("Abra", 25, "Psychic", new ImageIcon("assets/abra.jpg"), "Medium Slow", 62, 20, 15, 200);
	}

	public String[] getMove1Data(int level) {
		String name = "Confusion";
		String desc = "Abra hits the target with a weak telekinetic force.";
		String power = "50";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Hypnosis";
		String desc = "Abra uses a hypnotic suggestion to put the target to sleep.";
		String power = null;
		int minLevel = 3;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Psybeam";
		String desc = "Abra fires a peculiar psychic ray at the target.";
		String power = "65";
		int minLevel = 8;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Psyshock";
		String desc = "Abra strikes the target with a focused blast of psychic energy.";
		String power = "80";
		int minLevel = 13;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Psycho Cut";
		String desc = "Abra cuts the target with blades of psychic energy.";
		String power = "70";
		int minLevel = 18;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Zen Headbutt";
		String desc = "Abra strikes the target with a concentrated psychic blow.";
		String power = "80";
		int minLevel = 23;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Psychic";
		String desc = "Abra hits the target with a powerful telekinetic force.";
		String power = "90";
		int minLevel = 29;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Extrasensory";
		String desc = "Abra attacks the target with a strong wave of psychic energy.";
		String power = "80";
		int minLevel = 36;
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
		return new String[] {null, "sleep", null, null};
	}

	public String[] doMove3(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 65, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 70, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 90, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

}
