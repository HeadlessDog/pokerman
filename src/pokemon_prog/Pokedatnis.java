package pokemon_prog;

import java.awt.Image;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Pokedatnis {
	private static final String[] allSpecies = {"Pikachu", "Eevee", "Charmander", "Squirtle", "Bulbasaur", "Spheal", "Machop", "Ekans", "Sandshrew", "Pidgey", "Abra", "Caterpie", "Geodude", "Gastly", "Dratini", "Murkrow", "Aron", "Clefairy"};
	private static final Random RANDOM = new Random();
	private static final String SAVE_FILE = "pokemon_save.dat";
	
	public static void main(String[] args) {
		Pokedatnis game = new Pokedatnis();
		ArrayList<Pokemons> roster = Serialization.Deserialize(SAVE_FILE);
		if (roster.isEmpty())
			roster.add(new Pikachu());
		game.mainMenu(roster);
	}
	
	
	public String displayOptions(String title,String text, String[] options) {
		int answerIdx= JOptionPane.showOptionDialog(null,
				text, 
				title,
				JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
				null,
				options, options[0]);
		if(answerIdx < 0) return null; // dialog closed
		return options[answerIdx];
	}
	
	public String displayList(String title,String text, String[] options) {
		return (String)JOptionPane.showInputDialog(null,
				text, 
				title,
				JOptionPane.DEFAULT_OPTION,
				null,
				options, options[0]);
	}
	
	public void displayMessage(String title, String text) {
		JOptionPane.showMessageDialog(null, text, title, JOptionPane.PLAIN_MESSAGE);
	}
	
	public void displayMessage(String title, String text, ImageIcon image) {
		JOptionPane.showMessageDialog(null, text, title, JOptionPane.PLAIN_MESSAGE, image);
	}
	
	
	public void mainMenu(List<Pokemons> roster) {
		String[] options = {"Walk through the wild", "Inspect a Pokemon", "Delete all user data", "Quit"};
		while(true) {
			String choice = displayOptions("Pokemon", "What would you like to do?", options);
			if(choice == null || choice.equals("Quit")) {
				saveRoster(roster);
				return;
			}
			
			if(choice.equals(options[0])) {
				walkThroughWild(roster);
			} else if(choice.equals(options[2])) {
				deleteAllUserData(roster);
			} else {
				Pokemons pokemon = pickPokemon(roster);
				if(pokemon != null) inspectPokemon(pokemon);
			}
		}
	}
	
	private void saveRoster(List<Pokemons> roster) {
		Serialization.Serialize(new ArrayList<Pokemons>(roster), SAVE_FILE);
	}

	private void deleteAllUserData(List<Pokemons> roster) {
		int answer = JOptionPane.showConfirmDialog(null,
				"This will permanently delete your saved Pokemon and progress.\n"
				+ "A new game will start with a fresh Pikachu. Are you sure?",
				"Delete all user data", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		if(answer != JOptionPane.YES_OPTION) return;

		if(!Serialization.Delete(SAVE_FILE)) return;
		roster.clear();
		roster.add(new Pikachu());
		displayMessage("User data deleted", "Your saved data has been deleted. A new game has started.");
	}
	
	
	public Pokemons createPokemonObject(String species) {
		switch(species) {
		case "Pikachu": return new Pikachu();
		case "Eevee": return new Eevee();
		case "Charmander": return new Charmander();
		case "Squirtle": return new Squirtle();
		case "Bulbasaur": return new Bulbasaur();
		case "Spheal": return new Spheal();
		case "Machop": return new Machop();
		case "Ekans": return new Ekans();
		case "Sandshrew": return new Sandshrew();
		case "Pidgey": return new Pidgey();
		case "Abra": return new Abra();
		case "Caterpie": return new Caterpie();
		case "Geodude": return new Geodude();
		case "Gastly": return new Gastly();
		case "Dratini": return new Dratini();
		case "Murkrow": return new Murkrow();
		case "Aron": return new Aron();
		case "Clefairy": return new Clefairy();
		default: return null;
		}
	}
	
	public Pokemons pickPokemon(List<Pokemons> roster) {
		if(roster.isEmpty()) {
			displayMessage("Roster", "Your roster is empty.");
			return null;
		}
		String[] labels = new String[roster.size()];
		for(int i = 0; i < labels.length; i++)
			labels[i] = (i+1) + ": " + roster.get(i).getName() + " (Lv " + roster.get(i).getLevel() + ")";
		
		String choice = displayList("Roster", "Choose a Pokemon:", labels);
		if(choice == null) return null; // dialog cancelled
		return roster.get(Arrays.asList(labels).indexOf(choice));
	}
	
	public String statusText(Pokemons pokemon) {
		String[] names = {"paralysis", "burn", "poison", "sleep", "freeze", "unconscious"};
		boolean[] status = pokemon.getStatus();
		String text = "";
		for(int i = 0; i < status.length; i++)
			if(status[i]) text += names[i] + " ";
		return text.isEmpty() ? "none" : text.trim();
	}
	
	public void inspectPokemon(Pokemons pokemon) {
		int lvl = pokemon.getLevel();
		String moveText = "";
		for(int slot : availableMoves(pokemon)) {
			String[] move = getMoveData(pokemon, slot);
			moveText += "\n- " + move[0] + " (power " + (move[2] == null ? "-" : move[2]) + ")";
		}
		
		String text = pokemon.getName() + " (" + pokemon.getType() + ")"
				+ "\nLevel: " + lvl + "   EXP: " + pokemon.getExp() + "/" + pokemon.getExpToLevelUp()
				+ "\nHP: " + pokemon.getHp() + "/" + pokemon.getMaxHp()
				+ "\nAttack: " + pokemon.getAttack() + "   Defense: " + pokemon.getDefense()
				+ "\nStatus: " + statusText(pokemon)
				+ "\n\nMoves:" + moveText;
		displayMessage(pokemon.getName(), text, new ImageIcon(pokemon.getImage().getImage().getScaledInstance(200, -1, Image.SCALE_SMOOTH)));
	}
	
	public String[] getMoveData(Pokemons p, int slot) {
		int lvl = p.getLevel();
		switch(slot) {
		case 1: return p.getMove1Data(lvl);
		case 2: return p.getMove2Data(lvl);
		case 3: return p.getMove3Data(lvl);
		case 4: return p.getMove4Data(lvl);
		case 5: return p.getMove5Data(lvl);
		case 6: return p.getMove6Data(lvl);
		case 7: return p.getMove7Data(lvl);
		case 8: return p.getMove8Data(lvl);
		default: return null;
		}
	}
	
	public String[] useMove(Pokemons user, int slot, Pokemons target) {
		String type = target.getType();
		int def = target.getDefense();
		switch(slot) {
		case 1: return user.doMove1(type, def);
		case 2: return user.doMove2(type, def);
		case 3: return user.doMove3(type, def);
		case 4: return user.doMove4(type, def);
		case 5: return user.doMove5(type, def);
		case 6: return user.doMove6(type, def);
		case 7: return user.doMove7(type, def);
		case 8: return user.doMove8(type, def);
		default: return null;
		}
	}
	
	public List<Integer> availableMoves(Pokemons p) {
		List<Integer> slots = new ArrayList<>();
		for(int slot = 1; slot <= 8; slot++)
			if(getMoveData(p, slot) != null) slots.add(slot);
		return slots;
	}
	
	public void healPokemon(Pokemons p) {
		p.resetHp();
		p.resetStatus();
		p.resetAD();
	}
	
	public String statusTick(Pokemons p, String name) {
		int before = p.getHp();
		p.cycleEffect();
		return p.getHp() < before ? name + " lost " + (before - p.getHp()) + " HP to its status.\n" : "";
	}
	
	public double catchChance(Pokemons player, Pokemons wild) {
		double chance = wild.getBaseCatchChance() * (1 + player.getLevel() / 100.0) * (1 - wild.getLevel() / 200.0);
		return Math.max(1, Math.min(95, chance));
	}
	
	public void attemptCatch(Pokemons player, Pokemons wild, List<Pokemons> roster) {
		double chance = catchChance(player, wild);
		String answer = displayOptions("Catch", "Try to catch the wild " + wild.getName() + " (Lv " + wild.getLevel()
				+ ")?\nCatch chance: " + Math.round(chance) + "%", new String[] {"Throw ball", "Leave"});
		if(!"Throw ball".equals(answer)) return;
		
		if(RANDOM.nextDouble() * 100 < chance) {
			healPokemon(wild);
			roster.add(wild);
			displayMessage("Catch", "Gotcha! " + wild.getName() + " (Lv " + wild.getLevel() + ") joined your roster!");
		} else {
			displayMessage("Catch", "Oh no! " + wild.getName() + " broke free and ran away!");
		}
	}
	
	public Pokemons createWildPokemon(int playerLevel) {
		Pokemons wild = createPokemonObject(allSpecies[RANDOM.nextInt(allSpecies.length)]);
		int level = Math.max(1, playerLevel + RANDOM.nextInt(5) - 2);
		
		int guard = 0; // levels are gained through exp
		while(wild.getLevel() < level && guard++ < 200)
			wild.addExp(wild.getExpToLevelUp());
		return wild;
	}
	
	public String playMove(Pokemons user, int slot, Pokemons target, String userName, String targetName) {
		String log = userName + " used " + getMoveData(user, slot)[0] + "! ";
		String[] r = useMove(user, slot, target); // {damage, status, attackChange, defenseChange}
		
		if(r == null || (r[0] == null && r[1] == null && r[2] == null && r[3] == null))
			return log + "It had no effect.";
		
		int damage = r[0] == null ? 0 : Integer.parseInt(r[0]);
		if(r[0] != null && damage == 0)
			return log + "It doesn't affect " + targetName + "...";
		
		// attemptDamage rolls the dodge chance; 0 damage is used for moves that only apply effects
		if(!target.attemptDamage(damage))
			return log + targetName + " dodged!";
		
		if(r[0] != null) log += "It dealt " + damage + " damage. ";
		if(target.getHp() > 0) { // a fainted target gets no effects
			if(r[1] != null) {
				target.applyEffect(r[1]);
				log += targetName + " got " + r[1] + ". ";
			}
			if(r[2] != null) {
				target.changeAttack(Integer.parseInt(r[2]));
				log += targetName + "'s attack changed by " + r[2] + ". ";
			}
			if(r[3] != null) {
				target.changeDefense(Integer.parseInt(r[3]));
				log += targetName + "'s defense changed by " + r[3] + ". ";
			}
		}
		return log;
	}
	
	public String battleLine(Pokemons p, String name) {
		return name + " (Lv " + p.getLevel() + ")  HP " + p.getHp() + "/" + p.getMaxHp()
				+ "  ATK " + p.getAttack() + "  DEF " + p.getDefense() + "  Status: " + statusText(p);
	}
	
	public boolean fight(Pokemons player, Pokemons wild) {
		String myName = "Your " + player.getName(), wildName = "Wild " + wild.getName();
		List<Integer> mySlots = availableMoves(player);
		List<Integer> wildSlots = availableMoves(wild);
		
		String[] options = new String[mySlots.size() + 1];
		for(int i = 0; i < mySlots.size(); i++)
			options[i] = getMoveData(player, mySlots.get(i))[0];
		options[options.length - 1] = "Run";
		
		String log = "A " + wildName + " appeared!\n";
		while(player.getHp() > 0 && wild.getHp() > 0) {
			if(player.canAttack()) {
				String choice = displayList("Battle", log + "\n" + battleLine(player, myName) + "\n"
						+ battleLine(wild, wildName) + "\n\nChoose a move:", options);
				if(choice == null || choice.equals("Run")) {
					displayMessage("Battle", "You got away safely.");
					return false;
				}
				int slot = mySlots.get(Arrays.asList(options).indexOf(choice));
				log = playMove(player, slot, wild, myName, wildName) + "\n";
			} else {
				log += myName + " can't move!\n";
			}
			
			if(wild.getHp() > 0) {
				if(wild.canAttack()) {
					int slot = wildSlots.get(RANDOM.nextInt(wildSlots.size()));
					log += playMove(wild, slot, player, wildName, myName) + "\n";
				} else {
					log += wildName + " can't move!\n";
				}
			}
			
			if(player.getHp() > 0 && wild.getHp() > 0)
				log += statusTick(player, myName) + statusTick(wild, wildName);
		}
		
		boolean won = player.getHp() > 0;
		displayMessage("Battle", log + "\n" + (won ? wildName + " fainted!" : myName + " fainted... You blacked out."));
		return won;
	}
	
	public void walkThroughWild(List<Pokemons> roster) {
		Pokemons player = pickPokemon(roster);
		if(player == null) return;
		
		Pokemons wild = createWildPokemon(player.getLevel());
		boolean won = fight(player, wild);
		
		if(won) {
			int exp = wild.getDeathExp();
			boolean leveledUp = player.addExp(exp);
			displayMessage("Victory", "Your " + player.getName() + " gained " + exp + " EXP!"
					+ (leveledUp ? "\nIt grew to level " + player.getLevel() + "!" : ""));
			attemptCatch(player, wild, roster);
		}
		healPokemon(player);
	}
}