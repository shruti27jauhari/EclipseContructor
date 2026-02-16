package constructor;

public class TestConstructor {
	public static void main(String[] args) {
		Createconstructor c1 = new Createconstructor(1,"jay",98);
		Createconstructor c1_copy = new Createconstructor(c1);
		
		Createconstructor c2 = new Createconstructor();
		
	}

}
