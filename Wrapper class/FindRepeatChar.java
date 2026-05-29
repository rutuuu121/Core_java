/*
 * Q6. Find the first character in a string that does not repeat. 
 * Input :- aabbcdeff 
 * Output :- c 
 * Explanation / Logic: For each character, count its frequency using loop The first character with count = 1 is the answer
 */

public class FindRepeatChar {
	public static void main(String[] args) {
        String str = "aabbcdeff";
        
        for(int i = 0; i < str.length(); i++) {
            int count = 0;
            for(int j = 0; j < str.length(); j++) {
                if(str.charAt(i) == str.charAt(j))
                    count++;
            }
            
            if(count == 1) {
                System.out.println("First non-repeating: " + str.charAt(i));
                break;
            }
        }
    }
}
