
public class AudioFileFactory {
	
	public static AudioFile createAudioFile(String path) {
		String extension = null;
		if (path.contains(".")) {
			extension = path.substring(path.lastIndexOf(".")+1);
		}
		if (extension == null) {
			throw new RuntimeException("Unknown suffix for AudioFile \"" + path + "\"");
		} else {
			if(extension.equalsIgnoreCase("wav")) {
				WavFile file = new WavFile(path);
				return file;
			} else if (extension.equalsIgnoreCase("ogg") || extension.equalsIgnoreCase("mp3")) {
				TaggedFile file = new TaggedFile(path);
				return file;
			} else {
				throw new RuntimeException("Unknown suffix for AudioFile \"" + path + "\"");
			}
		}		
	}
}
