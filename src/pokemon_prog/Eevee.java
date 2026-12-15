package pokemon_prog;

import javax.swing.ImageIcon;

public class Eevee extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Eevee() {
		super("Eevee", 55, "Normal", new ImageIcon("assets/eevee.jpg"), "Medium Fast", 65, 55, 50, 45);
	}

	public String[] getMove1Data(int level) {
		String name = "Tackle";
		String desc = "Eevee charges into the target.";
		String power = "40";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Tail Whip";
		String desc = "Eevee wags its tail, lowering the target's Defense.";
		String power = null;
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Quick Attack";
		String desc = "Eevee lunges into the target with a quick physical strike.";
		String power = "40";
		int minLevel = 5;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Growl";
		String desc = "Eevee growls at the target, lowering its Attack.";
		String power = null;
		int minLevel = 8;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Bite";
		String desc = "Eevee bites the target with its sharp teeth.";
		String power = "60";
		int minLevel = 12;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Swift";
		String desc = "Eevee fires star-shaped rays at the target.";
		String power = "60";
		int minLevel = 18;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Body Slam";
		String desc = "Eevee slams its body into the target. It may cause paralysis.";
		String power = "85";
		int minLevel = 25;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Hyper Voice";
		String desc = "Eevee releases a powerful voice that damages the target.";
		String power = "90";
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
		return new String[] {null, null, null, "-1"};
	}

	public String[] doMove3(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		return new String[] {null, null, "-1", null};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 85, opposedDefense);
		String status = between(1, 100) <= 30 ? "paralysis" : null;
		return new String[] {Integer.toString(damage), status, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 90, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

}
