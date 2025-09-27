package com.nt.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.SeasonFinder;

public class DPTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src\\\\com\\\\nt\\\\config\\\\applicationContext.xml");
		
		Object obj = ctx.getBean("sf");
		
		SeasonFinder sfObj= (SeasonFinder) obj;
		
		String season = sfObj.getSeason();
		
		System.out.println("DPTest.main():season::" + season);
		
		ctx.close();		
		
		
	}

}
