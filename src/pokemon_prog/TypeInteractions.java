package pokemon_prog;

public class TypeInteractions {
	
	public static double getInteraction(String attackingType, String defendingType) {
		double[][] interactions = {
			    //  Nor  Fir  Wat  Ele  Gra  Ice  Fig  Poi  Gro  Fly  Psy  Bug  Roc  Gho  Dra  Dar  Ste  Fai
			    {   1,   1,   1,   1,   1,   1,   1,   1,   1,   1,   1,   1, 0.5,   0,   1,   1, 0.5,   1 }, // Normal
			    {   1, 0.5, 0.5,   1,   2,   2,   1,   1,   1,   1,   1,   2, 0.5,   1, 0.5,   1,   2,   1 }, // Fire
			    {   1,   2, 0.5,   1, 0.5,   1,   1,   1,   2,   1,   1,   1,   2,   1, 0.5,   1,   1,   1 }, // Water
			    {   1,   1,   2, 0.5, 0.5,   1,   1,   1,   0,   2,   1,   1,   1,   1, 0.5,   1,   1,   1 }, // Electric
			    {   1, 0.5,   2,   1, 0.5,   1,   1, 0.5,   2, 0.5,   1, 0.5,   2,   1, 0.5,   1, 0.5,   1 }, // Grass
			    {   1, 0.5, 0.5,   1,   2, 0.5,   1,   1,   2,   2,   1,   1,   1,   1,   2,   1, 0.5,   1 }, // Ice
			    {   2,   1,   1,   1,   1,   2,   1, 0.5,   1, 0.5, 0.5, 0.5,   2,   0,   1,   2,   2, 0.5 }, // Fighting
			    {   1,   1,   1,   1,   2,   1,   1, 0.5, 0.5,   1,   1,   1, 0.5, 0.5,   1,   1,   0,   2 }, // Poison
			    {   1,   2,   1,   2, 0.5,   1,   1,   2,   1,   0,   1, 0.5,   2,   1,   1,   1,   2,   1 }, // Ground
			    {   1,   1,   1, 0.5,   2,   1,   2,   1,   1,   1,   1,   2, 0.5,   1,   1,   1, 0.5,   1 }, // Flying
			    {   1,   1,   1,   1,   1,   1,   2,   2,   1,   1, 0.5,   1,   1,   1,   1,   0, 0.5,   1 }, // Psychic
			    {   1, 0.5,   1,   1,   2,   1, 0.5, 0.5,   1, 0.5,   2,   1,   1, 0.5,   1,   2, 0.5, 0.5 }, // Bug
			    {   1,   2,   1,   1,   1,   2, 0.5,   1, 0.5,   2,   1,   2,   1,   1,   1,   1, 0.5,   1 }, // Rock
			    {   0,   1,   1,   1,   1,   1,   1,   1,   1,   1,   2,   1,   1,   2,   1, 0.5,   1,   1 }, // Ghost
			    {   1,   1,   1,   1,   1,   1,   1,   1,   1,   1,   1,   1,   1,   1,   2,   1, 0.5,   0 }, // Dragon
			    {   1,   1,   1,   1,   1,   1, 0.5,   1,   1,   1,   2,   1,   1,   2,   1, 0.5,   1, 0.5 }, // Dark
			    {   1, 0.5, 0.5, 0.5,   1,   2,   1,   1,   1,   1,   1,   1,   2,   1,   1,   1, 0.5,   2 }, // Steel
			    {   1, 0.5,   1,   1,   1,   1,   2, 0.5,   1,   1,   1,   1,   1,   1,   2,   2, 0.5,   1 }  // Fairy
			};
		int attackingIdx, defendingIdx;
		switch (attackingType) {
	    case "Normal":   attackingIdx = 0;  break;
	    case "Fire":     attackingIdx = 1;  break;
	    case "Water":    attackingIdx = 2;  break;
	    case "Electric": attackingIdx = 3;  break;
	    case "Grass":    attackingIdx = 4;  break;
	    case "Ice":      attackingIdx = 5;  break;
	    case "Fighting": attackingIdx = 6;  break;
	    case "Poison":   attackingIdx = 7;  break;
	    case "Ground":   attackingIdx = 8;  break;
	    case "Flying":   attackingIdx = 9;  break;
	    case "Psychic":  attackingIdx = 10; break;
	    case "Bug":      attackingIdx = 11; break;
	    case "Rock":     attackingIdx = 12; break;
	    case "Ghost":    attackingIdx = 13; break;
	    case "Dragon":   attackingIdx = 14; break;
	    case "Dark":     attackingIdx = 15; break;
	    case "Steel":    attackingIdx = 16; break;
	    case "Fairy":    attackingIdx = 17; break;
	    default: attackingIdx = 0;
	}
	switch (defendingType) {
	    case "Normal":   defendingIdx = 0;  break;
	    case "Fire":     defendingIdx = 1;  break;
	    case "Water":    defendingIdx = 2;  break;
	    case "Electric": defendingIdx = 3;  break;
	    case "Grass":    defendingIdx = 4;  break;
	    case "Ice":      defendingIdx = 5;  break;
	    case "Fighting": defendingIdx = 6;  break;
	    case "Poison":   defendingIdx = 7;  break;
	    case "Ground":   defendingIdx = 8;  break;
	    case "Flying":   defendingIdx = 9;  break;
	    case "Psychic":  defendingIdx = 10; break;
	    case "Bug":      defendingIdx = 11; break;
	    case "Rock":     defendingIdx = 12; break;
	    case "Ghost":    defendingIdx = 13; break;
	    case "Dragon":   defendingIdx = 14; break;
	    case "Dark":     defendingIdx = 15; break;
	    case "Steel":    defendingIdx = 16; break;
	    case "Fairy":    defendingIdx = 17; break;
	    default: defendingIdx = 0;
	}

	return interactions[attackingIdx][defendingIdx];
	}
	
}
