package application;

import java.util.Arrays;
import java.util.Iterator;

public class City {
	
	private String cityName;
	private ArrayListClass<NextStageCity> cName;
	int stage =0;
	
	
	public City(String cityName) {
		super();
		this.cityName = cityName;
		this.cName = new ArrayListClass<>();
	}


	public String getCityName() {
		return cityName;
	}


	public void setCityName(String cityName) {
		this.cityName = cityName;
	}


	public ArrayListClass<NextStageCity> getcName() {
		return cName;
	}

	public void setcName(ArrayListClass<NextStageCity> cName) {
		this.cName = cName;
	}
	
	public void AddNextCity(NextStageCity nextcity) {
        cName.add(stage, nextcity);
    }
	
}
