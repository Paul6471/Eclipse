package studiplayer.audio;
public class AudioFileFactory {
	
	public static AudioFile createAudioFile(String path) throws NotPlayableException {
		String extension = null;
		if (path.contains(".")) {
			extension = path.substring(path.lastIndexOf(".")+1);
		}
		if (extension == null) {
			throw new NotPlayableException(path, "Unknown suffix for AudioFile");
		} else {
			if(extension.equalsIgnoreCase("wav")) {
				WavFile file = new WavFile(path);
				return file;
			} else if (extension.equalsIgnoreCase("ogg") || extension.equalsIgnoreCase("mp3")) {
				TaggedFile file = new TaggedFile(path);
				return file;
			} else {
				throw new NotPlayableException(path, "Unknown suffix for AudioFile");
			}
		}		
	}
}
