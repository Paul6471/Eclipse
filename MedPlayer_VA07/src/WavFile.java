import studiplayer.basic.WavParamReader;

public class WavFile extends SampledFile {
	
	public WavFile() {
		super();
		readAndSetDurationFromFile();
	}
	
	public WavFile(String path) {
		super(path);
		readAndSetDurationFromFile();
	}
	
	public void readAndSetDurationFromFile() {
		WavParamReader.readParams(getPathname());
		setDuration(computeDuration(WavParamReader.getNumberOfFrames(), WavParamReader.getFrameRate()));
	}
	
	public String toString() {
		return super.toString() + " - " + formatDuration();
	}
	
	public static long computeDuration(long numberOfFrames, float frameRate) {		
		return (long) (numberOfFrames/frameRate*1_000_000); //Zeit in Mikrosekunden
	}

}
