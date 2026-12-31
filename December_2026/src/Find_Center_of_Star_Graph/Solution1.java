package Find_Center_of_Star_Graph;

public class Solution1 {
	public int findCenter(int[][] edges) {
		int u1 = edges[0][0];
		int v1 = edges[0][1];
		int u2 = edges[1][0];
		int v2 = edges[1][1];

		if (u1 == u2 || u1 == v2) {
			return u1;
		} else if (v1 == u2 || v1 == v2) {
			return v1;
		} else {
			return v2;
		}
	}

	public static void main(String[] args) {
		int[][] edges = { { 1, 2 }, { 5, 1 }, { 1, 3 }, { 1, 4 } };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.findCenter(edges));
	}
}