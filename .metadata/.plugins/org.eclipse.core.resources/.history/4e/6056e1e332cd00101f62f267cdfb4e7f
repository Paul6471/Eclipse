package studiplayer.audio;

import java.util.Comparator;

public class DurationComparator implements Comparator<AudioFile> {

	@Override
	public int compare(AudioFile o1, AudioFile o2) {
		if(o1 == null || o2 == null) {
			throw new RuntimeException();
		}
		
		long duration1 = 0;
		long duration2 = 0;
		
		if(o1 instanceof SampledFile) {
			SampledFile s1 = (SampledFile) o1;
			duration1 = s1.getDuration();
		}
		
		if(o2 instanceof SampledFile) {
			SampledFile s2 = (SampledFile) o2;
			duration2 = s2.getDuration();
		}
		
		if(duration1 == duration2) {
			return 0;
		}
		if(duration1 < duration2) {
			return -1;
		}
		return 1;
	}



}
