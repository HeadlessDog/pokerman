package pokemon_prog;

import javax.swing.ImageIcon;

public class Pikachu extends Pokemons {
	private static final long serialVersionUID = -3798434616429341358L;

	public Pikachu() {
		super ("Pikachu", 35, "Electric", new ImageIcon("assets/pikachu.png"), "Medium Fast", 82, 55, 40, 75);
		
	}
	
	public String[] getMove1Data(int level) {
		String name = "Nuzzle";
		String desc = "The user attacks by nuzzling its electrified cheeks against the target. This also leaves the target with paralysis.";
		String power = "20";
		int minLevel = 0;
		if(level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}
	
	public String[] getMove2Data(int level) {
		String name = "Charm";
		String desc = "A move that charms the target into complacency, sharply reducing its Attack power.";
		String power = null;
		int minLevel = 0;
		if(level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove3Data(int level) {
		String name = "Thunder Shock";
		String desc = "An Electric-type attack. Has a one-in-ten chance of paralyzing the target.";
		String power = "40";
		int minLevel = 2;
		if(level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}
	
	public String[] getMove4Data(int level) {
		String name = "Tail Whip";
		String desc = "The user wags its tail cutely, making the target lower its guard and reducing its Defense.";
		String power = null;
		int minLevel = 5;
		if(level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove5Data(int level) {
		String name = "Thunder Wave";
		String desc = "A weak electric charge is launched at the target and paralyzes it. Has no effect on Ground-type targets.";
		String power = null;
		int minLevel = 10;
		if(level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove6Data(int level) {
		String name = "Thunderbolt";
		String desc = "A strong electric blast crashes down on the target. It has a one-in-ten chance of paralyzing the target.";
		String power = "90";
		int minLevel = 26;
		if(level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove7Data(int level) {
		String name = "Discharge";
		String desc = "The user lets loose a flare of electricity. It has a three-in-ten chance of paralyzing the target.";
		String power = "80";
		int minLevel = 37;
		if(level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}

	public String[] getMove8Data(int level) {
		String name = "Thunder";
		String desc = "A wicked thunderbolt is dropped on the target. It has a three-in-ten chance of paralyzing the target.";
		String power = "110";
		int minLevel = 50;
		if(level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}
	
	public String[] doMove1(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 20, opposedDefense);
		return new String[] {Integer.toString(damage), "paralysis", null, null};
	}


	public String[] doMove2(String defendingType, int opposedDefense) {
		return new String[] {null, null, "-2", null};
	}

	public String[] doMove3(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 40, opposedDefense);
		boolean inflictsStatus = between(0,100) <= 10;
		if(inflictsStatus)
			return new String[] {Integer.toString(damage), "paralysis", null, null};
		else
			return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove4(String defendingType, int opposedDefense) {
		return new String[] {null, null, null, "-1"};
	}

	public String[] doMove5(String defendingType, int opposedDefense) {
		// Ground types are immune to Electric moves, so the paralysis does nothing
		if(TypeInteractions.getInteraction(getType(), defendingType) == 0)
			return new String[] {null, null, null, null};
		return new String[] {null, "paralysis", null, null};
	}

	public String[] doMove6(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 90, opposedDefense);
		boolean inflictsStatus = between(0,100) <= 10;
		if(inflictsStatus)
			return new String[] {Integer.toString(damage), "paralysis", null, null};
		else
			return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove7(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 80, opposedDefense);
		boolean inflictsStatus = between(0,100) <= 30;
		if(inflictsStatus)
			return new String[] {Integer.toString(damage), "paralysis", null, null};
		else
			return new String[] {Integer.toString(damage), null, null, null};
	}

	public String[] doMove8(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 110, opposedDefense);
		boolean inflictsStatus = between(0,100) <= 30;
		if(inflictsStatus)
			return new String[] {Integer.toString(damage), "paralysis", null, null};
		else
			return new String[] {Integer.toString(damage), null, null, null};
	}

	

	

	
}