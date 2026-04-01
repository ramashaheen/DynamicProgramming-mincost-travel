package application;

public class NextStageCity {
	
	private String Nextcity;
	private int PCost;
	private int HCost;
	private int dist;
	
	
	public NextStageCity(String nextcity, int pCost, int hCost ) {
		 
		this.Nextcity = nextcity;
		this.PCost = pCost;
		this.HCost = hCost;
		this.dist = getDist();
	}


	public String getNextcity() {
		return Nextcity;
	}


	public void setNextcity(String nextcity) {
		Nextcity = nextcity;
	}


	public int getPCost() {
		return PCost;
	}


	public void setPCost(int pCost) {
		PCost = pCost;
	}


	public int getHCost() {
		return HCost;
	}


	public void setHCost(int hCost) {
		HCost = hCost;
	}


	public int getDist() {
		return PCost + HCost;
	}


	public void setDist(int dist) {
		this.dist = dist;
	}
	
	

}
