import java.util.ArrayList;
//Name: Daisuke Watanabe
//R 07.04.12 Schedule Checker (AT)(R)
public class CanAttend {

	//precondition: Wether the meeting date can be attended or not.
	//postcondition: The meeting have been checked. If yes, no conflict at all.
	public static boolean canAttend(ArrayList<MeetingInterval> meetings) {
		//your implementation here
		System.out.println(meetings);
		//replace me with actual logic please!
        for (MeetingInterval mA : meetings){
            for (MeetingInterval mZ : meetings){
                if (mA.getStart() < mZ.getStart() && mZ.getStart() < mA.getEnd()){
                    return false;
                }
            }
        }
        return true;
	}
	public static void main(String[] args) {
		ArrayList<MeetingInterval> meet = new ArrayList<MeetingInterval>();
		for(int i =0; i<10; i++) {
			int start = (int)(Math.random()*2399);
			int end = start + ((int)(Math.random()*(2399-start)));
			meet.add(new MeetingInterval(start, end));
		}
		System.out.println(canAttend(meet) ? "There is no conflict with attending "+meet+" meetings":"Can't attend "+meet+" meetings due to conflict");
		//please include additional testing here!
        meet.clear();
        meet.add(new MeetingInterval(120,200));
        meet.add(new MeetingInterval(60,100));
        System.out.println(canAttend(meet) ? "There is no conflict with attending "+meet+" meetings":"Can't attend "+meet+" meetings due to conflict");
	}
}

