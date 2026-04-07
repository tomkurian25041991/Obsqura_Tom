package Demo_Package;

public class excelCode 
{

	import java.util.ArrayList;
	import java.util.HashSet;
	import java.util.List;
	import java.util.Set;

	public class MainDemo {

		public static void main(String[] args) {
		//create set 
			Set<String> set =new HashSet<>();
			set.add("apple");
			set.add("banana");
			set.add("orange");
			set.add("kiwi");
			set.add("apple");
			System.out.println(set);
			//remove 
			set.remove("banana");
			System.out.println(set);
			//contains 
			System.out.println(set.contains("apple"));
			//size
			System.out.println(set.size());
			//isEmpty()
			System.out.println(set.isEmpty());
			////iterator 
			///
			//create another set
			Set<String> set2 =new HashSet<>();
			set2.add("mango");
			set2.add("banana");
			set2.add("orange");
			
			System.out.println(set2);
			//addAll()
			set.addAll(set2);
			System.out.println(set);
			//removeAll()
			set.removeAll(set2);
			System.out.println(set);
	set2.add("apple");
			//retainAll()
	      set.retainAll(set2);
	      System.out.println(set);
	      set.clear();
	      System.out.println(set);
		}

		}
	
}
