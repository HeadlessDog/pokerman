package pokemon_prog;

import javax.swing.ImageIcon;

public class Pikachu extends Pokemons {
	private static final long serialVersionUID = -3798434616429341358L;

	public Pikachu() {
		super ("Pikachu", 35, "Electric", new ImageIcon("assets/elektriskaisPImg.jpg"), "Medium Fast", 82, 55, 40);
		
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
		int minLevel = 0;
		if(level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, Integer.toString(minLevel)};
	}
	
	@Override
	public String[] getMove4Data(int level) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] getMove5Data(int level) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] getMove6Data(int level) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] getMove7Data(int level) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] getMove8Data(int level) {
		// TODO Auto-generated method stub
		return null;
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

	@Override
	public String[] doMove4(String defendingType, int opposedDefense) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] doMove5(String defendingType, int opposedDefense) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] doMove6(String defendingType, int opposedDefense) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] doMove7(String defendingType, int opposedDefense) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] doMove8(String defendingType, int opposedDefense) {
		// TODO Auto-generated method stub
		return null;
	}

	

	

	
}
