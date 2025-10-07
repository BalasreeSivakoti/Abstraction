package Abstraction;

public class length_exp {
public void length_1()
{
	// initializing the values
	
	int [] a= {10,20,30,40,50,60,70,80,90};
	
	// size of the container
	
	int count=a.length;
	System.out.println("The size of the container is :"+count);
	
	// loop iteration for given initializing
	
	for(int i=0;i<=a.length;i++)
	{
		System.out.println("The given values are :"+a[i]);
		System.out.println("The place of the given values are :"+i);
	}
}
	public static void main(String[] args) {
		length_exp obj=new length_exp();
		obj.length_1();
	}

}
