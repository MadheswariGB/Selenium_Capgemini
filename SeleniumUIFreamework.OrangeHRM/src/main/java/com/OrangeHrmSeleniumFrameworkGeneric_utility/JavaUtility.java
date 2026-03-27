package com.OrangeHrmSeleniumFrameworkGeneric_utility;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.UUID;
public class JavaUtility {
	
		//Generate Random Number
		public int getRandomNumber(int range) {
			Random random = new Random();
			int randomNumberInRange = random.nextInt(range);
			return randomNumberInRange;
		}
		//Generate Current Date
		public String getCurrentDate(String dateFormat) {
			Date date = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
			return sdf.format(date);
		}
		
		//Counting days
		public  String getRequiredDate(int days) {
			Date date = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("dd-mm-yyyy");
			sdf.format(date);
			Calendar cal = sdf.getCalendar();
			cal.add(Calendar.DAY_OF_MONTH, days);
			return sdf.format(cal.getTime());
		}
		
		//Generate Random Value(Alphanumeric)
		public String getRandomValue() {
			UUID randomData = UUID.randomUUID();
			return randomData.toString().replaceAll("[^a-zA-Z]", "");
		}
	}


