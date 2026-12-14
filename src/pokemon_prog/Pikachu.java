package pokemon_prog;

import javax.swing.ImageIcon;

public class Pikachu extends Pokemons {
	private static final long serialVersionUID = -3798434616429341358L;

	public Pikachu() {
		super ("Pikachu", 35, "Electric", new ImageIcon("assets/elektriskaisPImg.jpg"), "Medium Fast", 82);
		
	}
	
	public String[] getMove1Data(int level) {
		String name = "nuzzle";
		String desc = "The user attacks by nuzzling its electrified cheeks against the target. This also leaves the target with paralysis.";
		String power = "20";
		String status = "paralysis";
		int minLevel = 0;
		if(level < minLevel)
			return null;
		else
			return new String[] {name, desc, power, status, Integer.toString(minLevel)};
	}
	
	@Override
	public String[] getMove2Data() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] getMove3Data() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] getMove4Data() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] getMove5Data() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] getMove6Data() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] getMove7Data() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] getMove8Data() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] doMove1(String defendingType, int opposedDefense) {
		int damage = (int)calculateOutgoingDamage(defendingType, 20, opposedDefense);
		return new String[] {Integer.toString(damage), "paralysis"};
	}

	@Override
	public String[] doMove2(String defendingType, int opposedDefense) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] doMove3(String defendingType, int opposedDefense) {
		// TODO Auto-generated method stub
		return null;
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
