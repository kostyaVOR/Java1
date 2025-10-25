public class Car {
	private int id;
	private String marka;
	private String model;
	private int year;
	private String color;
	private double price;
	private String regNum;

	public Car(int id, String marka, String model, int year, String color, double price, String regNum) {
        this.id = id;
        this.marka = marka;
        this.model = model;
        this.year = year;
        this.color = color;
        this.price = price;
        this.regNum = regNum;
    	}
	public int getId() {
        	return id;
    	}

    	public String getMarka() {
        	return marka;
   	}

    	public String getModel() {
        	return model;
    	}

    	public int getYear() {
        	return year;
    	}

    	public String getColor() {
        	return color;
    	}

    	public double getPrice() {
        	return price;
    	}

    	public String getRegNum() {
        	return regNum;
    	}
		public void setId(int id) {
        	this.id = id;
    	}

    	public void setMarka(String marka) {
        	this.marka = marka;
    	}

    	public void setModel(String model) {
        	this.model = model;
    	}

    	public void setYear(int year) {
        	this.year = year;
    	}

    	public void setColor(String color) {
        	this.color = color;
    	}

    	public void setPrice(double price) {
        	this.price = price;
    	}

    	public void setRegNum(String regNum) {
        	this.regNum = regNum;
    	}
}
