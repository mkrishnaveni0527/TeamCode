package module1programs;

public class Globalvariablescope {
	static int a=100;
    static int  b =200;
    static void add()
    {
    	int c=a+b;
    	System.out.println(c);
    }
static void sub() {
	int c=a-b;
	System.out.println(c);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
add();
sub();
	}

}
