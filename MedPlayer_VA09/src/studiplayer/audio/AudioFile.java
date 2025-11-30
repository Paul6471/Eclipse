package studiplayer.audio;
import java.io.File;

public abstract class AudioFile {
	
	private String pathname = null;
	private String filename = null;
	private String author = null;
	private String title = null;
	
	public AudioFile() {
		
	}
	
	public AudioFile(String path) throws NotPlayableException {
		parsePathname(path);
		parseFilename(filename);
		File audioFile = new File(pathname);
		if(!audioFile.canRead()) {
			throw new NotPlayableException(pathname, "audio file cannot be read");
		}
	}
	
	public String toString() {
		if(author == (null) || author.equals("")) {
			return getTitle();
		} else {
			return (getAuthor() + " - " + getTitle());
		}
	}
	
	public void parsePathname(String path) {
		
		//Entferne doppelte Separatoren
		while(path.contains("//") || path.contains("\\\\")) {
			path = path.replace("//", "/");
			path = path.replace("\\\\", "\\");
		}
		
		//Falls nicht Windows, korrigiere Laufwerksangabe, ersetze Separatoren
		if (!isWindows()) {
			if(path.length()>1 && path.charAt(1) == ':') {
				path = "/" + path.charAt(0) + path.substring(2);
				path = path.replace("\\", "/");
			} else {
				path = path.replace("\\", "/");
			}
		} else {
			//Falls Windows, ersetze Separatoren
			path = path.replace("/", "\\");
		}
		//Neuen Pfad speichern
		pathname = path;
		//Filename speichern, basierend darauf, ob ein Pfadtrenner vorhanden ist, oder nicht
		if(pathname.contains("/")) {
			int lastSeparator = pathname.lastIndexOf("/");
			filename = pathname.substring(lastSeparator+1);
		} else if(pathname.contains("\\")) {
			int lastSeparator = pathname.lastIndexOf("\\");
			filename = pathname.substring(lastSeparator+1);
		} else {
			filename = pathname;
		}
		
		//Entfernung überflüssiger Leerzeichen
		filename = filename.trim();
		pathname = pathname.trim();
		
	}
	
	public void parseFilename(String filenameToParse) {
		//Entfernt Endung
		if(filenameToParse.contains(".")) {
			filenameToParse = filenameToParse.substring(0, filenameToParse.lastIndexOf("."));
		}
		//Falls kein Autor
		if(!filenameToParse.contains(" - ")) {
			author = "";
			title = filenameToParse;
		} else {
			//Falls Autor
			int trenner = filenameToParse.indexOf(" - ");
			author = filenameToParse.substring(0, trenner);
			title = filenameToParse.substring(trenner+3);
		}
		//Entfernen überflüssiger Leerzeichen
		author = author.trim();
		title = title.trim();	
	}
	
	public String getPathname() {
		return pathname;	
	}
	
	public String getFilename() {
		return filename;		
	}
	
	public String getAuthor() {
		return author;
	}
	
	public String getTitle() {
		return title;
	}
	
	private boolean isWindows() {
		return System.getProperty("os.name").toLowerCase()
		.indexOf("win") >= 0;
	}
	
	public abstract void play() throws NotPlayableException;
	
	public abstract void togglePause();
	
	public abstract void stop();
	
	public abstract String formatDuration();
	
	public abstract String formatPosition();
	
	public void setAuthor(String newAuthor) {
		author = newAuthor;
	}
	
	public void setTitle(String newTitle) {
		title = newTitle;
	}
	
	
}
