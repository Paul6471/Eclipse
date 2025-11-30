package studiplayer.audio;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class PlayList implements Iterable<AudioFile>{
	
	private LinkedList<AudioFile> list = new LinkedList<>();
	private int current;
	private String search = null;
	private SortCriterion sortCriterion;

	public PlayList() {
		setCurrent(0);
		sortCriterion = SortCriterion.DEFAULT;
	}
	
	public PlayList(String m3uPathname) {
		loadFromM3U(m3uPathname);
		sortCriterion = SortCriterion.DEFAULT;
	}
	
	public void add(AudioFile file) {
		list.add(file);
	}
	
	public void remove(AudioFile file) {
		list.remove(file);
	}
	
	public int size() {
		return list.size();
	}
	
	public AudioFile currentAudioFile() {
		if (list.size() == 0 || current >= list.size()) {
			return null;
		} else {
			return list.get(current);
		}				
	}
	
	public void nextSong() {
		if (current >= (list.size()-1))	{   //Index liegt jenseits der Liste oder auf letztem Listenelement
			setCurrent(0);
		} else {
			setCurrent(current+1);
		}
	}
	
	public void loadFromM3U(String pathname) {
		//Initialisierung der Liste
		while(list.size()>0) {
			list.remove();
		}
		setCurrent(0);
		
		Scanner scanner = null;	
		try {
			// open the file for reading
			scanner = new Scanner(new File(pathname));
			
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				// add  line to result list
				if (!line.startsWith("#") && !line.trim().isEmpty()) {
					try {
						add(AudioFileFactory.createAudioFile(line));
					} catch (NotPlayableException e) {
						System.err.println("Cannot create audio file: " + line);
						e.printStackTrace();
					}
					
				}
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		} finally {
			try {
				System.out.println("File " + pathname + " read!");
				scanner.close();	
			} catch (Exception e) {
				// ignore; probably because file could not be opened
			}
		}
	}
	
	public void saveAsM3U(String pathname) {
		FileWriter writer = null;
		String sep = System.getProperty("line.separator");
		
		try {
			// create the file if it does not exist, otherwise reset the file
			// and open it for writing
			writer = new FileWriter(pathname);
			for (AudioFile file : list) {
				// write the current line + newline char
				writer.write(file.getPathname() + sep);
			}
		} catch (IOException e) {
			throw new RuntimeException("Unable to write file " + pathname + "!");
		} finally {
			try {
				System.out.println("File " + pathname + " written!");
				// close the file writing back all buffers
				writer.close();
			} catch (Exception e) {
				// ignore exception; probably because file could not be opened
			}
		}
	}
	
	public List<AudioFile> getList(){
		return list;
	}
	
	public int getCurrent() {
		return current;
	}
	
	public void setCurrent(int newCurrent) {
		current = newCurrent;
	}

	public String getSearch() {
		return search;
	}

	public void setSearch(String search) {
		this.search = search;
	}

	public SortCriterion getSortCriterion() {
		return sortCriterion;
	}

	public void setSortCriterion(SortCriterion sortCriterion) {
		this.sortCriterion = sortCriterion;
	}

	@Override
	public Iterator<AudioFile> iterator() {
		return new ControllablePlayListIterator(list, search, sortCriterion);
	}
	
	public Iterator<AudioFile> iterator(String search, SortCriterion sortcriterion) {
		return new ControllablePlayListIterator(list, search, sortCriterion);
	}
	
	
}
