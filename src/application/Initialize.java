package application;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;

public class Initialize {

	NextStageCity NextCity;
	ArrayListClass<City> city;
			
	int numofCities;
	String start;
	String end ;
	int[][] minCost;
	int[][] path;
	
	
	public Initialize() {
		super();
	}

	public void LoadData(File file) {
		
		city = new ArrayListClass<>();
		
		String line;
		City c = null;

		try(BufferedReader buffer = new BufferedReader(new FileReader(file))){
		    numofCities = Integer.parseInt(buffer.readLine());
			String cities = buffer.readLine();
			String[] cityparts = cities.split(", ");
		    start = cityparts[0];
		    end = cityparts[1];
		    
		    line=buffer.readLine();
		    String destination =null;
				int petrol=0;
				 int hotel=0;
			while((line)!=null) {
				
				if(line.trim().isEmpty()) {
					continue;
				}
				
				String[] lineParts = line.split(", ");
				String cName = lineParts[0];
				c = new City(cName);
				/*for(City exist : city) {
					if(exist.getCityName().equals(cName)) {
						c = exist;
						break;
					}
				}
				if(city == null) {
					c = new City(cName);
					for (int i = 0; i < city.length; i++) {
						city[i] = c;
					}
					
				}*/
				
				//city = new City[lineParts.length-1];
				 for (int i = 1; i < lineParts.length; i++) {
	                    // Remove the brackets
	                    String[] costs = lineParts[i].substring(1, lineParts[i].length() - 1).split(",");
	                     destination = costs[0];
	                     petrol = Integer.parseInt(costs[1].trim());
	                     hotel = Integer.parseInt(costs[2].trim());
	                    NextStageCity NextCity = new NextStageCity(destination, petrol, hotel);
	                }
		               

			}
			c.AddNextCity(new NextStageCity(destination, petrol, hotel));
			
			 /*System.out.println("City: " + c.getCityName());
             for (NextStageCity dist : c.getcName()) {
                 System.out.println("  -> Destination: " + dist.getNextcity() +
                         ", Petrol Cost: " + dist.getPCost() +
                         ", Hotel Cost: " + dist.getHCost());
             }*/
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	
}
