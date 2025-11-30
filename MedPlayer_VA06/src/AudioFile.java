
public class AudioFile {
	
	String pathname = null;
	String filename = null;
	String author = null;
	String title = null;
	
	public AudioFile() {
		
	}
	
	public AudioFile(String path) {
		parsePathname(path);
		parseFilename(filename);
	}
	
	public String toString() {
		if(getAuthor().equals("")) {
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
	
	
}
