package com.nt.sbeans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("sf")
public class SeasonFinder {
	
	@Autowired
	private LocalDate date;
	
//	public void setDate(LocalDate date) {
//		this.date = date;
//	}

	public String getSeason() {
		
		String season = "";
		int c = date.getMonthValue();
		
		switch (c) {
	    case 3: case 4: case 5:
	    	season= "Summer";
	        break;
	    case 6: case 7: case 8:
	    	season= "Monsoon";
	        break;
	    case 9: case 10: case 11:
	    	season= "Autumn";
	        break;
	    case 12: case 1: case 2:
	    	season= "Winter";
	        break;
	    default:
	    	season= "Invalid month";
		}
		
		return season;
	}
	
	
}		
