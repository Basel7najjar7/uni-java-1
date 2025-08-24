import java.util.concurrent.ForkJoinPool;

public class Car {
	private String name;
	private int maxSpeed;
	private float price;
	private int model;
	
	
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setModel(int m){
	    if(m>=2015)	{
	    	model = m;
	    }else
	    	System.out.println("NO");
	}
	
	public int getModel(){
		return model;
	}

}
