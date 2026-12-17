package pokemon_prog;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class Serialization {

	public static String savePath(String fileName) {
		return System.getProperty("user.home") + File.separator + ".pokemon_prog" + File.separator + fileName;
	}

	public static void Serialize(ArrayList<Pokemons> pokemonList, String fName) {
		File parent = new File(fName).getAbsoluteFile().getParentFile();
		if (parent != null) parent.mkdirs();
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fName))) {
			oos.writeObject(pokemonList);
		} catch (FileNotFoundException e) {
			JOptionPane.showMessageDialog(null, "Save file could not be created!\n"
					+ new File(fName).getAbsolutePath() + "\n" + e.getMessage(),
					"Error", JOptionPane.ERROR_MESSAGE);
		} catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Error serializing Pokemon data!\n" + e,
					"Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	@SuppressWarnings("unchecked")
	public static ArrayList<Pokemons> Deserialize(String fName) {
		File saveFile = new File(fName);
		if (!saveFile.exists()) return new ArrayList<Pokemons>();

		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(saveFile))) {
			Object loadedObject = ois.readObject();
			if (!(loadedObject instanceof ArrayList<?>))
				throw new InvalidObjectException("The save file does not contain a Pokemon roster.");

			ArrayList<?> loadedList = (ArrayList<?>) loadedObject;
			for (Object item : loadedList) {
				if (!(item instanceof Pokemons))
					throw new InvalidObjectException("The save file contains an invalid roster entry.");
			}
			return (ArrayList<Pokemons>) loadedList;
		} catch (FileNotFoundException e) {
			return new ArrayList<Pokemons>();
		} catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Error reading saved Pokemon data!\n" + e,
					"Error", JOptionPane.ERROR_MESSAGE);
		} catch (ClassNotFoundException e) {
			JOptionPane.showMessageDialog(null, "A Pokemon class in the save file could not be found!\n" + e,
					"Error", JOptionPane.ERROR_MESSAGE);
		}
		return new ArrayList<Pokemons>();
	}

	public static boolean Delete(String fName) {
		File saveFile = new File(fName);
		if (!saveFile.exists()) return true;
		if (saveFile.delete()) return true;

		JOptionPane.showMessageDialog(null, "Could not delete the save file.\n"
				+ "Close any program using it and try again.",
				"Error", JOptionPane.ERROR_MESSAGE);
		return false;
	}
}