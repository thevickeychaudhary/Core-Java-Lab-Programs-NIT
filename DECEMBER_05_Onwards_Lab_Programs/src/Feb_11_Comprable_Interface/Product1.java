package Feb_11_Comprable_Interface;

public record Product1(Integer ProdNumber,String ProdName,Double ProdPrice) implements Comparable<Product1>
{

	@Override
	public int compareTo(Product1 p2) {
		
		return this.ProdNumber-p2.ProdNumber;
	}

	
}
