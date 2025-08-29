package Feb_12_Collections;

public record Product(Integer pid,String pname) 
{
      public Product
      {
    	  if(pid<0)
    	  {
    		   throw new  IllegalArgumentException("Invalid id");
    	  }
      }
}
