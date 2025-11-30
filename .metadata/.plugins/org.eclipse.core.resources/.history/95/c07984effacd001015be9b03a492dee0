package studiplayer.audio;

import java.util.Comparator;

public class AlbumComparator implements Comparator<AudioFile> {

	@Override
	public int compare(AudioFile o1, AudioFile o2) {
		if(o1 == null || o2 == null) {
			throw new RuntimeException();
		}
		
		String album1 = null;
		String album2 = null;
		
		if(o1 instanceof TaggedFile) {
			TaggedFile t1 = (TaggedFile) o1;
			album1 = t1.getAlbum();
		}
		
		if(o2 instanceof TaggedFile) {
			TaggedFile t2 = (TaggedFile) o2;
			album2 = t2.getAlbum();
		}
		
		if (album1 == null && album2 == null) {
			return 0;
		}
		if (album1 == null) {
			return -1;
		}
		 if (album2 == null) {
			 return 1;
		}
		return album1.compareTo(album2);
	}

}
