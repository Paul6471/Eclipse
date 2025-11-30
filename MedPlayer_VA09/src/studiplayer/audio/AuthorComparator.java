package studiplayer.audio;

import java.util.Comparator;

public class AuthorComparator implements Comparator<AudioFile> {

	public int compare(AudioFile o1, AudioFile o2) {
		if(o1 == null || o2 == null) {
			throw new RuntimeException();
		}
		
		if (o1.getAuthor() == null && o2.getAuthor() == null) {
			return 0;
		}
		if (o1.getAuthor() == null) {
			return -1;
		}
		 if (o2.getAuthor() == null) {
			 return 1;
		}
        return o1.getAuthor().compareTo(o2.getAuthor());
	}

}
