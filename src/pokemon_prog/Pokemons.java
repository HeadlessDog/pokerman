package pokemon_prog;

import java.io.Serializable;
import java.util.Random;

import javax.swing.ImageIcon;

abstract class Pokemons implements Serializable{
	private static final long serialVersionUID = -2413415899928070561L;
	private static final Random RANDOM = new Random();
	
	private String name;
	private int basehp;
	private int maxhp;
	private int currenthp;
	private int level;
	private int exp;
	private String type;
	private boolean paralysis, burn, poison, sleep, freeze, unconscious;
	private int sleepLength;
	private int baseAttack, baseDefense;
	private int baseCatchChance;
	private int attack, defense;
	private String imagePath;
	private transient ImageIcon image; // reloaded from imagePath, never saved
	private int killBaseExp;
	private String expGroup;
	
	protected Pokemons(String name, int basehp, String type, String imagePath,
			String expGroup, int killBaseExp, int baseAttack, int baseDefense, int baseCatchChance) {
		this.name = name;
		this.maxhp = calculateMaxHp(level);
		this.basehp = basehp;
		resetHp();
		this.type = type;
		this.imagePath = imagePath;
		this.expGroup = expGroup;
		this.killBaseExp = killBaseExp;
		this.level = 1;
		this.exp =0;
		this.baseAttack = baseAttack;
		this.baseDefense = baseDefense;
		this.baseCatchChance = baseCatchChance;
		sleepLength=0;
		resetAD();
	}
	
	public String getName() {return name;}
	public int getMaxHp() {return maxhp;}
	public int getHp() {return currenthp;}
	public int getDefense() {return defense;}
	public int getAttack() {return attack;}
	public int getBaseDefense() {return baseDefense;}
	public int getBaseAttack() {return baseAttack;}
	public int getBaseCatchChance() {return baseCatchChance;}
	public int getSleepLength() {return sleepLength;}
	public int getLevel() {return level;}
	public int getExp() {return exp;}
	public int getExpToLevelUp() {return LevelUpGroups.getExpToNextLevel(level, expGroup);} 
	public int getDeathExp() {return killBaseExp*level/7;}
	public String getType() {return type;}
	public boolean[] getStatus() {return new boolean[] {paralysis, burn, poison, sleep, freeze, unconscious};}
	public ImageIcon getImage() {
		if(image == null) image = loadIcon(imagePath);
		return image;
	}
	
	private static ImageIcon loadIcon(String path) {
		if(path == null) return null;
		java.net.URL url = Pokemons.class.getResource("/" + path);
		if(url == null) url = Pokemons.class.getResource(path);
		if(url == null) url = findInJar(path);
		return url != null ? new ImageIcon(url) : new ImageIcon(path);
	}
	
	private static java.net.URL findInJar(String path) {
		String wanted = path.substring(path.lastIndexOf('/') + 1).toLowerCase();
		String baseName = wanted.contains(".") ? wanted.substring(0, wanted.lastIndexOf('.')) : wanted;
		try {
			java.io.File jar = new java.io.File(Pokemons.class.getProtectionDomain().getCodeSource().getLocation().toURI());
			if(!jar.isFile()) return null;
			try(java.util.jar.JarFile jarFile = new java.util.jar.JarFile(jar)) {
				java.util.Enumeration<java.util.jar.JarEntry> entries = jarFile.entries();
				while(entries.hasMoreElements()) {
					String entry = entries.nextElement().getName();
					String file = entry.substring(entry.lastIndexOf('/') + 1).toLowerCase();
					if(file.equals(wanted) || file.matches(java.util.regex.Pattern.quote(baseName) + "\\.(png|jpg|jpeg|gif)"))
						return Pokemons.class.getResource("/" + entry);
				}
			}
		} catch(Exception e) {
			// not running from a jar
		}
		return null;
	}
	
	protected void resetHp() {
		currenthp = maxhp;
	}
	
	public void resetAD() {
		attack = baseAttack;
		defense = baseDefense;
	}
	
	protected void resetStatus() {
		unconscious = false;;
		paralysis = false;
		burn = false;
		poison = false;
		sleep = false;
		freeze = false;
	}
	
	protected boolean levelUp() {
		int oldLevel = level;
		int requiredExp = LevelUpGroups.getExpToNextLevel(level, expGroup);
		while(exp>=requiredExp) {
			level++;
			exp -=requiredExp;
			
			maxhp = calculateMaxHp(level);
			currenthp=maxhp;
			
			requiredExp = LevelUpGroups.getExpToNextLevel(level, expGroup);
		}
		if(oldLevel < level)
			return true;
		else return false;
	}
	
	public void cycleEffect() {
		if(burn) takeDamage(maxhp/16);
		if(poison) takeDamage(maxhp/8);
		if(sleep) {sleepLength--; if(sleepLength<=0)sleep =false;}
		if(freeze) {freeze = between(0, 100) <= 20;}
	}
	
	protected boolean canAttack() {
		if(sleep || freeze) return false;
		else if(paralysis) return between(0, 100) >= 25;
		else return true;
	}
	
	public void applyEffect(String effect) {
		switch(effect) {
		case "paralysis":paralysis =true;break;
		case "burn":burn =true;break;
		case "poison":poison =true;break;
		case "sleep":sleep =true; sleepLength =3;break;
		case "freeze":freeze =true;break;
		default:break;
		}
	}
	
	public void removeEffect(String effect) {
		switch(effect) {
		case "paralysis":paralysis =false;break;
		case "burn":burn =false;break;
		case "poison":poison =false;break;
		case "sleep":sleep =false; sleepLength =0;break;
		case "freeze":freeze =false;break;
		default:break;
		}
	}
	
	protected int between(int min, int max) {
        return RANDOM.nextInt(max - min + 1) + min;
    }
	
	protected void takeDamage(int damage) {		
		int newhp = currenthp-damage;
		currenthp = Math.max(0, newhp);
		
		if(currenthp <= 0) {
			currenthp =0;
			resetStatus();
			unconscious = true;
			return;
		}
	}
	
	private int calculateMaxHp(int pokemonLevel) {
		return ((2 * basehp + 15) * pokemonLevel) / 100 + pokemonLevel + 10;
	}
	
	protected double calculateOutgoingDamage(String defendingType, double power, double opposedDefense) {
		double baseDamage = (2*(double)level/5)+2;
		double unmodifiedDamage = ((baseDamage*power*((double)attack/opposedDefense))/50)+2;
		double modifiedDamage = unmodifiedDamage*TypeInteractions.getInteraction(type, defendingType);
		return modifiedDamage;
	}
	
	public boolean attemptDamage(int damage) {
		boolean dodged = between(0, 100) <= 25;
		
		if(!dodged) { takeDamage(damage); return true;}
		else return false;
	}
	
	public boolean addExp(int newExp) {
		exp += newExp;
		return levelUp();
	}
	
	public void changeAttack(int newAttack) {
		int minAttack = Math.max(0, baseAttack-6);
		int maxAttack = baseAttack+6;
		
		attack = Math.min(Math.max(minAttack, attack += newAttack), maxAttack);
	}
	public void changeDefense(int newDefense) {
		int minDefense = Math.max(0, baseDefense-6);
		int maxDefense = baseDefense+6;
		defense = Math.min(Math.max(minDefense, defense += newDefense), maxDefense);
	}
	
	public abstract String[] getMove1Data(int level); // move name, desc, move power, move status effect, move min level
	public abstract String[] getMove2Data(int level);
	public abstract String[] getMove3Data(int level);
	public abstract String[] getMove4Data(int level);
	public abstract String[] getMove5Data(int level);
	public abstract String[] getMove6Data(int level);
	public abstract String[] getMove7Data(int level);
	public abstract String[] getMove8Data(int level);
	
	public abstract String[] doMove1(String defendingType, int opposedDefense); // move damage, move status
	public abstract String[] doMove2(String defendingType, int opposedDefense);
	public abstract String[] doMove3(String defendingType, int opposedDefense);
	public abstract String[] doMove4(String defendingType, int opposedDefense);
	public abstract String[] doMove5(String defendingType, int opposedDefense);
	public abstract String[] doMove6(String defendingType, int opposedDefense);
	public abstract String[] doMove7(String defendingType, int opposedDefense);
	public abstract String[] doMove8(String defendingType, int opposedDefense);
}