package accessModifier_protected_public;
import day7_AccessModifiers.Protected_Public;

/*// Protected access Modifiers
public class Main extends Protected_Public{

	public static void main(String[] args) {
		
		Main m = new Main();
		
		m.a=20; 
		m.show(); 

	}

}*/

//Public access modifiers
public class Main{

	public static void main(String[] args) {
		
		Protected_Public pp = new Protected_Public();
		
		pp.d=100; 
		pp.show(); 

	}

}