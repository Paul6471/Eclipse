package studiplayer.audio;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ControllablePlayListIterator implements Iterator<AudioFile> {
	
	private List<AudioFile> list;
	private int current;
	
	public ControllablePlayListIterator(List<AudioFile> audioFileList) {
		list = audioFileList;
		current = 0;
	}
	
	public ControllablePlayListIterator(List<AudioFile> audioFileList, String search, SortCriterion sortCriterion) {
		current = 0;
		this.list = sortPlayList(audioFileList, search, sortCriterion);
	}
	
	private List<AudioFile> sortPlayList(List<AudioFile> audioFileList, String search, SortCriterion sortCriterion) {
		List<AudioFile> result = new ArrayList<>(audioFileList);
		
		//Suche nicht leer
		if (search != null && !search.trim().isEmpty()) {
			
			//search = search.toLowerCase();
			String s = search.toLowerCase();
			
			//for (AudioFile file : audioFileList) {
				//Prüfen nach Titel, Author 
			//	if(file.getTitle().toLowerCase().contains(search) || file.getAuthor().toLowerCase().contains(search)) {
			//		result.add(file);
			//	}
				//Prüfen nach Album, falls TaggedFile
			//	if(file instanceof TaggedFile) {
			//		TaggedFile tf = (TaggedFile) file;
			//		String album = tf.getAlbum();
			//		if(album != null && album.toLowerCase().contains(search)) {
			//			result.add(file);
			//		}
			//	}
			//}
			result.removeIf(file -> {
		        boolean match =
		            file.getTitle().toLowerCase().contains(s) ||
		            file.getAuthor().toLowerCase().contains(s) ||
		            (file instanceof TaggedFile tf &&
		             tf.getAlbum() != null &&
		             tf.getAlbum().toLowerCase().contains(s));
		        return !match;
		    });
		} //else {
		//	result.addAll(audioFileList);
		//}
		
		//Sortierung der finalen Liste
		if(sortCriterion == SortCriterion.DEFAULT) {}
		if(sortCriterion == SortCriterion.ALBUM) {
			result.sort(new AlbumComparator());
		}
		if(sortCriterion == SortCriterion.AUTHOR) {
			result.sort(new AuthorComparator());
		}
		if(sortCriterion == SortCriterion.DURATION) {
			result.sort(new DurationComparator());
		}
		if(sortCriterion == SortCriterion.TITLE) {
			result.sort(new TitleComparator());			
		}
		return result;
	}

	public boolean hasNext() {
		return current < list.size();
	}

	public AudioFile next() {
		AudioFile next = list.get(current);
		current ++;
		return next;
	}
	
	public AudioFile jumpToAudioFile(AudioFile file) {
		int index = list.indexOf(file);
		
		if(index != -1 && index < list.size()-1) {
			current = index + 1;
			return file;
		} else if (index == list.size()-1){
			current = index + 1;
			return file;
		} else {
			return null;
		}
	}

	 int getCurrent() {
		return current;
	}

	void setCurrent(int current) {
		this.current = current;
	}

	 List<AudioFile> getList() {
		return list;
	}

	private void setList(List<AudioFile> list) {
		this.list = list;
	}
	
	
	
}

