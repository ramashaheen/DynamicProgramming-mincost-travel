package application;

public class Connection {

	private String path;
	private int cost;
	
	public Connection(String path, int cost) {
		this.path = path;
		this.cost = cost;
	}

	public String getPath() {
		return path;
	}
	
	public int getCost() {
		return cost;
	}

}
