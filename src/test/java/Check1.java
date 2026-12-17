
public class Check1 {
	
	
	public void dm1() {
		
		System.out.println("dm1");
	}

public void dm2() {
		
		System.out.println("dm2");
	}

public void dm3() {
	
	System.out.println("dm3");
}


public void combine() {
	dm1() ;
	dm2();
	dm3();
	
	
}
	public static void main(String[] args) {
		
		Check1 c=new Check1();
		c.combine();
		c.dm1();
		c.dm2();
		c.dm3();
	}

}
