package Traffic_Signal_Color;

public class Solution1 {
	public String trafficSignal(int timer) {
		if (timer == 0) {
			return "Green";
		} else if (timer == 30) {
			return "Orange";
		} else if (timer > 30 && timer <= 90) {
			return "Red";
		} else {
			return "Invalid";
		}
	}

	public static void main(String[] args) {
		int timer = 30;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.trafficSignal(timer));
	}
}