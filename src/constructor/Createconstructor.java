package constructor;

public class Createconstructor {
		int roll;
		String name;
		int marks;
		
		Createconstructor(Createconstructor s){
			System.out.println("copy contructor");
			roll=s.roll;
			name=s.name;
			marks=s.marks;
		}
		
		Createconstructor(){
			System.out.println("contructor zero parameter");
		}

		Createconstructor(int r,String n,int m){
			System.out.println("contructor3");
			roll=r;
			name=n;
			marks=m;
			
		}

	}

