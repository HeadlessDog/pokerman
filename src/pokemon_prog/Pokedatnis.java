package pokemon_prog;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import javax.swing.JOptionPane;

public class Pokedatnis {
	private static final String[] allSpecies = {"Pikachu"};
	private static final Random RANDOM = new Random();
	
	public static void main(String[] args) {
		Pokedatnis game = new Pokedatnis();
		List<Pokemons> roster = new ArrayList<>();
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
	
	
	public void mainMenu(List<Pokemons> roster) {
		String[] options = {"Walk through the wild", "Inspect a Pokemon", "Quit"};
		while(true) {
			String choice = displayOptions("Pokemon", "What would you like to do?", options);
			if(choice == null || choice.equals("Quit")) return;
			
			if(choice.equals(options[0])) {
				//...
			} else {
				Pokemons pokemon = pickPokemon(roster);
				if(pokemon != null) inspectPokemon(pokemon);
			}
		}
	}
	
	
	public Pokemons createPokemonObject(String species) {
		switch(species) {
		case "Pikachu":return new Pikachu();
		//...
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
				+ "\nCatch chance: " + pokemon.getBaseCatchChance() + "%"
				+ "\nStatus: " + statusText(pokemon)
				+ "\n\nMoves:" + moveText;
		displayMessage(pokemon.getName(), text);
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
	
	
	
}