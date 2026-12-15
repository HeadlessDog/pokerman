package pokemon_prog;

import java.awt.Image;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Pokedatnis {
	private static final String[] allSpecies = {"Pikachu"};
	private static final String[] allStatuses = {"paralysis", "burn", "poison", "sleep", "freeze", "unconscious"};
	
	public static void main(String[] args) {
		List<Pokemons> roster = new ArrayList<>();
		roster.add(createPokemonObject("Pikachu"));
		inspectPokemon(pickPokemon(roster));	
	}
	
	public static void displayText(String title,  String text) {
		JOptionPane.showMessageDialog(null, text, title, JOptionPane.PLAIN_MESSAGE);
	}
	
	public static void displayText(String title,  String text, ImageIcon image) {
		JOptionPane.showMessageDialog(null, text, title, JOptionPane.PLAIN_MESSAGE, image);
	}
	
	public String displayOptions(String title,String text, String[] options) {
		int answerIdx= JOptionPane.showOptionDialog(null,
				text, 
				title,
				JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
				null,
				options, options[0]);
		return options[answerIdx];
	}
	
	public static String displayList(String title,String text, String[] options) {
		return (String)JOptionPane.showInputDialog(null,
				text, 
				title,
				JOptionPane.DEFAULT_OPTION,
				null,
				options, options[0]);
	}
	
	public static Pokemons createPokemonObject(String species) {
		switch(species) {
		case "Pikachu":return new Pikachu();
		//...
		default: return null;
		}
	}
	
	public static void inspectPokemon(Pokemons pokemon) {
		boolean[] status = pokemon.getStatus();
		String statuses = "";
		
		for(int i = 0; i < status.length; i++)
			if(status[i]) statuses += allStatuses[i] + " ";
		if(statuses.isEmpty()) statuses = "none";
		
		int lvl = pokemon.getLevel();
		String[][] moves = {pokemon.getMove1Data(lvl), pokemon.getMove2Data(lvl), pokemon.getMove3Data(lvl),
				pokemon.getMove4Data(lvl), pokemon.getMove5Data(lvl), pokemon.getMove6Data(lvl),
				pokemon.getMove7Data(lvl), pokemon.getMove8Data(lvl)};
		String moveText = "";
		for(String[] move : moves)
			if(move != null) moveText += "\n- " + move[0] + " (power " + (move[2] == null ? "-" : move[2]) + ")";
		
		String text = pokemon.getName() + " (" + pokemon.getType() + ")"
				+ "\nLevel: " + lvl + "   EXP: " + pokemon.getExp() + "/" + pokemon.getExpToLevelUp()
				+ "\nHP: " + pokemon.getHp() + "/" + pokemon.getMaxHp()
				+ "\nAttack: " + pokemon.getAttack() + "   Defense: " + pokemon.getDefense()
				+ "\nStatus: " + statuses
				+ "\n\nMoves:" + moveText;
		displayText(pokemon.getName(), text, new ImageIcon(pokemon.getImage().getImage().getScaledInstance(200, -1, Image.SCALE_SMOOTH)));
	}
	
	
	public static Pokemons pickPokemon(List<Pokemons> roster) {
		if(roster.isEmpty()) {
			displayText("Oops!", "Your roster is empty.");
			return null;
		}
		String[] labels = new String[roster.size()];
		for(int i = 0; i < labels.length; i++)
			labels[i] = (i+1) + ": " + roster.get(i).getName() + " (Lv " + roster.get(i).getLevel() + ")";
		
		String choice = displayList("Roster", "Choose a Pokemon:", labels);
		if(choice == null) return null;
		return roster.get(Arrays.asList(labels).indexOf(choice));
	}
	
}
