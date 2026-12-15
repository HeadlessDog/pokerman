package pokemon_prog;

import javax.swing.ImageIcon;

public class Murkrow extends Pokemons {
	private static final long serialVersionUID = 1L;

	public Murkrow() {
		super("Murkrow", 60, "Dark", new ImageIcon("assets/murkrow.jpg"), "Medium Slow", 81, 85, 42, 30);
	}

	public String[] getMove1Data(int level) {
		String name = "Pursuit";
		String desc = "Murkrow strikes the target with a sudden dark attack.";
		String power = "40";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove2Data(int level) {
		String name = "Snarl";
		String desc = "Murkrow releases a menacing growl that damages the target and lowers its Attack.";
		String power = "55";
		int minLevel = 0;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Feint Attack";
		String desc = "Murkrow hits the target with a deceptive dark strike.";
		String power = "60";
		int minLevel = 5;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove4Data(int level) {
		String name = "Screech";
		String desc = "Murkrow lets out a harsh screech, lowering the target's Defense.";
		String power = null;
		int minLevel = 10;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Assurance";
		String desc = "Murkrow strikes the target with a forceful dark attack.";
		String power = "60";
		int minLevel = 15;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Sucker Punch";
		String desc = "Murkrow hits the target with a sudden dark blow.";
		String power = "70";
		int minLevel = 20;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Dark Pulse";
		String desc = "Murkrow blasts the target with a pulse of dark energy.";
		String power = "80";
		int minLevel = 25;
		if (level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Night Slash";
		String desc = "Murkrow slashes the target with a darkened claw.";
		String power = "70";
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
		int damage = (int)calculateOutgoingDamage(defendingType, 55, opposedDefense);
		return new String[] {Integer.toString(damage), null, "-1", null};
	}

	public String[] doMove3(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 60, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		return new String[] {null, null, null, "-2"};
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
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 70, opposedDefense);
		return new String[] {Integer.toString(damage), null, null, null};
	}

}
