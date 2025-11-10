

public class Custommer {
	public static void main(String [] args) {
		int[] cut_id = {301,302,303,304,305};
		int key =  30;
		int i;
		for(i=0; i<cut_id.length ; i++) {
			if(cut_id[i] == key) {
				System.out.print("Element is found");
				break;
			}
		}
		
		if (i == cut_id.length) {
            System.out.println("Element not found");
            }
		}
}