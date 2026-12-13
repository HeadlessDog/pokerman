package pokemon_prog;

public class LevelUpGroups {
	public static int getExpToNextLevel(int level, String group) {
		switch(group) {
			case "Fast": return (int)(4*Math.pow(level, 3))/5;
			case "Medium Fast":return (int)(4*Math.pow(level, 3));
			case "Medium Slow": return (int)(6/5*Math.pow(level, 3) - 15*Math.pow(level, 2) + 100*level -140);
			case "Slow":return(int)(5*Math.pow(level, 3))/4;
			default: return (int)(4*Math.pow(level, 3));
		}
	}
}
