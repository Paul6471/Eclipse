package studiplayer.audio;
import studiplayer.basic.BasicPlayer;

public abstract class SampledFile extends AudioFile {
	
	private long duration = 0;
	
	public SampledFile() {
		super();
	}
	
	public SampledFile(String path) throws NotPlayableException {
		super(path);
	}
	
	public void play() throws NotPlayableException {
		try {
			BasicPlayer.play(getPathname());
		} catch (Exception e) {
			throw new NotPlayableException(getPathname(), e);
		}
		
		
	}
	
	public void togglePause() {
		BasicPlayer.togglePause();
	}
	
	public void stop() {
		BasicPlayer.stop();
	}
	
	public String formatDuration() {
		return timeFormatter(duration);
	}
	
	public String formatPosition() {
		return timeFormatter(BasicPlayer.getPosition());		
	}
	
	public static String timeFormatter(long timeInMicroSeconds) {
		if(timeInMicroSeconds < 0) {
			throw new RuntimeException("time cannot be formatted: value of timeInMicroSeconds is negative");
		}
		if(timeInMicroSeconds >= 6_000_000_000L) {
			throw new RuntimeException("time cannot be formatted: value of timeInMicroSeconds exceeds 100 minutes");
		}
		long secondsTotal = timeInMicroSeconds/1_000_000;
		long mins = secondsTotal/(60);
		long secs = secondsTotal%(60);
		return String.format("%02d:%02d", mins, secs);
	}
	
	public long getDuration() {
		return duration;
	}
	
	public void setDuration(long newDuration) {
		duration = newDuration;
	}

}
