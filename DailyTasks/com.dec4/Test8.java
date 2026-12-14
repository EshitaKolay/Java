//multiple inheritance 
package com.dec4;
interface A1{
	void a1() ;
}
interface B1{
	static String name="Java";
	void a2();
}
//multiple inheritance
interface C1 extends A1,B1{
	void a3();
}
class D1 implements C1{

	@Override
	public void a1() {
		System.out.println("A1 Method");
		
	}

	@Override
	public void a2() {
		System.out.println("A2 Method");
		
	}

	@Override
	public void a3() {
		System.out.println("A3 Method");
		
	}
	
}

public class Test8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		D1 d=new D1();
		d.a1();
		d.a2();
		d.a3();
		System.out.println("Lanaguage name:"+D1.name);
	}

}
