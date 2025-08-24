
public class Rectangle {
	private int width;
	private int height;
	
	void setWidth (int width){
		this.width = width;
	}
	int getWidth (int width){
		return width;
	}
	
	void setHeight (int height){
		this.height = height;
	}
	int getheight (int height){
		return height;
	}
	
	int Area() {
		return this.width*this.height;
	}
}
