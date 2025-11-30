package studiplayer.audio;

import java.util.Arrays;
import java.util.List;

public class Test {
	
	public static void main(String[] args) throws NotPlayableException {
		PlayList pl = new PlayList();
		pl.add(new TaggedFile("audiofiles/Rock 812.mp3"));
		pl.add(new TaggedFile("audiofiles/Eisbach Deep Snow.ogg"));
		pl.add(new TaggedFile("audiofiles/wellenmeister_awakening.ogg"));
		// Verändern Sie folgende Konfigurationen
		pl.setSearch("");
		pl.setSortCriterion(SortCriterion.TITLE);
		// Beispiel für Iteration mit for-each
		for(AudioFile file: pl) {
		System.out.println(file);
		}

	}

}
