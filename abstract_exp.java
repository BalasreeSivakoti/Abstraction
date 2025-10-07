package Abstraction;
abstract class bala
{
	abstract public void class_A();
	abstract public void class_B();
	
}
class sree extends bala
{
	public void class_A()
	{
		System.out.println("This is selenium");
	}
	public void class_B()
	{
		System.out.println("This is java");
	}
}
public class abstract_exp {

	public static void main(String[] args) {
		sree obj=new sree();
		obj.class_A();
		obj.class_B();
	}

}
