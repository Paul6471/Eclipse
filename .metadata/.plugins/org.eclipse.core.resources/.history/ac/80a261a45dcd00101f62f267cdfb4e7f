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
		List<AudioFile> result = new ArrayList<>();
		
		//Suche nicht leer
		if (search != null && !search.trim().isEmpty()) {
			
			search = search.toLowerCase();
			
			for (AudioFile file : audioFileList) {
				//Prüfen nach Titel, Author 
				if(file.getTitle().toLowerCase().contains(search) || file.getAuthor().toLowerCase().contains(search)) {
					result.add(file);
				}
				//Prüfen nach Album, falls TaggedFile
				if(file instanceof TaggedFile) {
					TaggedFile tf = (TaggedFile) file;
					String album = tf.getAlbum();
					if(album != null && album.toLowerCase().contains(search)) {
						result.add(file);
					}
				}
			}
		} else {
			result.addAll(audioFileList);
		}
		
		//Sortierung der finalen Liste
		if(sortCriterion == SortCriterion.DEFAULT) {
			list = result;
		}
		if(sortCriterion == SortCriterion.ALBUM) {
			result.sort(new AlbumComparator());
			list = result;
		}
		if(sortCriterion == SortCriterion.AUTHOR) {
			result.sort(new AuthorComparator());
			list = result;
		}
		if(sortCriterion == SortCriterion.DURATION) {
			result.sort(new DurationComparator());
			list = result;
		}
		if(sortCriterion == SortCriterion.TITLE) {
			result.sort(new TitleComparator());
			list = result;
		}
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
			current = list.size();
			return file;
		} else {
			return null;
		}
	}
}

