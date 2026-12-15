package pokemon_prog;

import javax.swing.ImageIcon;

public class Spheal extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Spheal() {
		super("Spheal", 70, "Ice", new ImageIcon("assets/spheal.png"), "Medium Slow", 65, 40, 50, 255);
	}

	public String[] getMove1Data(int level) {
		String name = "Tackle";
		String desc = "Spheal rolls into the target.";
		String power = "40";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Growl";
		String desc = "Spheal growls at the target, lowering its Attack.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Powder Snow";
		String desc = "Spheal blasts the target with freezing snow. It may cause freeze.";
		String power = "40";
		int minLevel = 5;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Ice Shard";
		String desc = "Spheal strikes the target with a sharp piece of ice.";
		String power = "40";
		int minLevel = 10;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Aurora Beam";
		String desc = "Spheal fires a colorful beam of icy energy at the target.";
		String power = "65";
		int minLevel = 15;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Ice Fang";
		String desc = "Spheal bites the target with icy fangs. It may cause freeze.";
		String power = "65";
		int minLevel = 20;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Ice Beam";
		String desc = "Spheal fires a powerful beam of ice. It may cause freeze.";
		String power = "90";
		int minLevel = 27;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Blizzard";
		String desc = "Spheal blasts the target with a fierce snowstorm. It may cause freeze.";
		String power = "110";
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
		return new String[] {null, null, "-1", null};
	}

	public String[] doMove3(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		String status = between(1, 100) <= 10 ? "freeze" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 65, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 65, opposedDefense);
		String status = between(1, 100) <= 10 ? "freeze" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 90, opposedDefense);
		String status = between(1, 100) <= 10 ? "freeze" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 110, opposedDefense);
		String status = between(1, 100) <= 10 ? "freeze" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

}
