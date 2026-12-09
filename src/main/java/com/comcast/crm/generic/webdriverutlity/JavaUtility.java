package com.comcast.crm.generic.webdriverutlity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int getRandomNumber() {
		
		Random random=new Random();
		int randomInt=random.nextInt(1000);
		return randomInt;
		
	}
	
	public String getSystemDateYYYDDMM() {
		
		Date dateOj= new Date();
		
		SimpleDateFormat sim = new SimpleDateFormat("yyy-MM-dd");
		String date = sim.format(dateOj);
		return date;
	}
	
	public String getReqDateYYYYMMDD(int days){
		Date dateObj =new Date();
	    SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
	    Calendar cal = Calendar.getInstance();
	    cal.add(Calendar.DAY_OF_MONTH,days);
	    String  reqDate= sdf.format(cal.getTime());
	    return reqDate;		
	}
}
