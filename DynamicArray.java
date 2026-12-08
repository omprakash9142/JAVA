class MyDynamicArray
{
	int arr[],count;
	MyDynamicArray(int size)
	{
		arr=new int[size];
	}
   public void printArray()
   {
	   for(int i=0;i<count;i++)
	   {
		   System.out.println(arr[i]);
	   }
   }
   public void insert(int element)
   {
	   if(arr.length==count)
	   {
		  int newarr[]=new int[count*2];
		  System.arraycopy(arr, 0, newarr, 0, count); //copy array
		   arr=newarr; //reference new array to old array. 
	  }
	   arr[count++]=element;
   }
}
public class DynamicArray
{
	public static void main(String []args)
	{
		MyDynamicArray number=new MyDynamicArray(3);
		number.insert(10);
		number.insert(50);
		number.insert(40);
		number.insert(30);
	    number.insert(60);
		number.printArray();
	}
}