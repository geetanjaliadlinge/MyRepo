package java_Practice;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Set;
public class Character_Count {

	public static void main(String[] args) {
		
		String s = "Welcome to Java";
		
		LinkedHashMap<Character, Integer> m = new LinkedHashMap<>();
		
		for(int i=0;i<s.length();i++) {
			
			if (!(m.containsKey(s.charAt(i)))) {
					m.put(s.charAt(i), 1);
					
			} else {
				m.put(s.charAt(i), m.get(s.charAt(i)) + 1);
			}
		}
		Set<Entry<Character, Integer>> ss = m.entrySet();

		for (Entry<Character, Integer> e : ss) {
			System.out.println(e.getKey() + " : " + e.getValue());
		}

	}

}
