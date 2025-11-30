package studiplayer.audio;
import studiplayer.basic.WavParamReader;

public class WavFile extends SampledFile {
	
	public WavFile() throws NotPlayableException {
		super();
		readAndSetDurationFromFile();
	}
	
	public WavFile(String path) throws NotPlayableException {
		super(path);
		readAndSetDurationFromFile();
	}
	
	public void readAndSetDurationFromFile() throws NotPlayableException {
		try {
			WavParamReader.readParams(getPathname());
		} catch (Exception e) {
			throw new NotPlayableException(getPathname(), "Cannot read parameters", e);
		}
		
		setDuration(computeDuration(WavParamReader.getNumberOfFrames(), WavParamReader.getFrameRate()));
	}
	
	public String toString() {
		return super.toString() + " - " + formatDuration();
	}
	
	public static long computeDuration(long numberOfFrames, float frameRate) {		
		return (long) (numberOfFrames/frameRate*1_000_000); //Zeit in Mikrosekunden
	}

}
