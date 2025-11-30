import java.util.Map;

import studiplayer.basic.TagReader;

public class TaggedFile extends SampledFile {
	
	private String album = null;
	
	public TaggedFile() {
		super();
		readAndStoreTags();
	}
	
	public TaggedFile(String path) {
		super(path);
		readAndStoreTags();
	}
	
	public void readAndStoreTags() {
		Map<String, Object> tagMap = TagReader.readTags(getPathname());
		if(tagMap.get("title")!=null) {
			setTitle((String)tagMap.get("title"));
			setTitle(getTitle().trim());
		}
		
		if(tagMap.get("author")!=null) {
			setAuthor((String)tagMap.get("author"));
			setAuthor(getAuthor().trim());
		}
		
		if(tagMap.get("album")!=null) {
			setAlbum((String)tagMap.get("album"));
			setAlbum(getAlbum().trim());
		}
		
		if(tagMap.get("duration")!=null) {
			setDuration((long)tagMap.get("duration"));
		}
	}
	
	public String toString() {
		if(album==null) {
			return super.toString() + " - " + formatDuration();
		} else {
			return super.toString() + " - " + album + " - " + formatDuration();
		}		
	}
	
	public String getAlbum() {
		return album;
	}
	
	public void setAlbum(String newAlbum) {
		album = newAlbum;
	}

}
