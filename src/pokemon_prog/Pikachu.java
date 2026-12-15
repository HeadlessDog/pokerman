package pokemon_prog;

import javax.swing.ImageIcon;

public class Pikachu extends Pokemons {
	private static final long serialVersionUID = -3798434616429341358L;

	public Pikachu() {
		super("Pikachu", 35, "Electric", new ImageIcon("assets/pikachu.png"), "Medium Fast", 82, 55, 40, 75);
	}

	public String[] getMove1Data(int level) {
		String name = "Nuzzle";
		String desc = "Pikachu rubs its electrified cheeks against the target, causing paralysis.";
		String power = "20";
		int minLevel = 0;
		if (level < minLevel) return null;
		return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Charm";
		String desc = "Pikachu charms the target, sharply lowering its Attack.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel) return null;
		return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Thunder Shock";
		String desc = "Pikachu fires an electric shock at the target. It may cause paralysis.";
		String power = "40";
		int minLevel = 2;
		if (level < minLevel) return null;
		return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Tail Whip";
		String desc = "Pikachu wags its tail, lowering the target's Defense.";
		String power = null;
		int minLevel = 5;
		if (level < minLevel) return null;
		return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Spark";
		String desc = "Pikachu strikes the target with an electric charge. It may cause paralysis.";
		String power = "65";
		int minLevel = 10;
		if (level < minLevel) return null;
		return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Thunderbolt";
		String desc = "Pikachu fires a strong bolt of electricity at the target. It may cause paralysis.";
		String power = "90";
		int minLevel = 26;
		if (level < minLevel) return null;
		return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Discharge";
		String desc = "Pikachu releases a burst of electricity. It may cause paralysis.";
		String power = "80";
		int minLevel = 37;
		if (level < minLevel) return null;
		return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Thunder";
		String desc = "Pikachu strikes the target with a powerful bolt of lightning. It may cause paralysis.";
		String power = "110";
		int minLevel = 50;
		if (level < minLevel) return null;
		return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] doMove1(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 20, opposedDefense);
		String status = "paralysis";
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove2(String defendingType, int opposedDefense) {
		return new String[] {null, null, "-2", null};
	}

	public String[] doMove3(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		String status = between(1, 100) <= 10 ? "paralysis" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		return new String[] {null, null, null, "-1"};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 65, opposedDefense);
		String status = between(1, 100) <= 30 ? "paralysis" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 90, opposedDefense);
		String status = between(1, 100) <= 10 ? "paralysis" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		String status = between(1, 100) <= 30 ? "paralysis" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 110, opposedDefense);
		String status = between(1, 100) <= 30 ? "paralysis" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

}
