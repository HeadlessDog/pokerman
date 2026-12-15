package pokemon_prog;

import javax.swing.ImageIcon;

public class Pidgey extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Pidgey() {
		super("Pidgey", 40, "Flying", new ImageIcon("assets/pidgey.png"), "Medium Slow", 50, 45, 40, 255);
	}

	public String[] getMove1Data(int level) {
		String name = "Tackle";
		String desc = "Pidgey charges into the target.";
		String power = "40";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Growl";
		String desc = "Pidgey chirps at the target, lowering its Attack.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Gust";
		String desc = "Pidgey strikes the target with a gust of wind.";
		String power = "40";
		int minLevel = 5;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Quick Attack";
		String desc = "Pidgey lunges into the target with a quick strike.";
		String power = "40";
		int minLevel = 9;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Feather Dance";
		String desc = "Pidgey scatters feathers that distract the target and lower its Attack.";
		String power = null;
		int minLevel = 13;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Wing Attack";
		String desc = "Pidgey strikes the target with its wings.";
		String power = "60";
		int minLevel = 17;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Air Cutter";
		String desc = "Pidgey sends a cutting gust of air at the target.";
		String power = "60";
		int minLevel = 25;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Hurricane";
		String desc = "Pidgey unleashes a powerful blast of wind at the target.";
		String power = "110";
		int minLevel = 33;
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
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		return new String[] {null, null, "-2", null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 110, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

}
