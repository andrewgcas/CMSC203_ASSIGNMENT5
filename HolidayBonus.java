/*
 * Class: CMSC203 
 * Instructor:
 * Description: (Give a brief description for each Class)
 * Due: MM/DD/YYYY
 * Platform/compiler:
 * I pledge that I have completed the programming assignment independently.
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Andrew Castro-Palma
*/

public class HolidayBonus extends Object {
	private static double HIGHEST_BONUS=5000.0;
	private static double LOWEST_BONUS = 1000.0;
	private static double BONUS =2000.0;
	HolidayBonus(){
		
	}
	
	public static double[] calculateHolidayBonus(double[][] data){
		int rows = data.length;
		double[] bonus = new double[rows];
		
		int maxCol =0;
		
		for(int r = 0; r < rows; r++) {
			if(data[r].length > maxCol) {
				maxCol = data[r].length;
			}
		}
		
		
		for(int col = 0; col < maxCol;col++) {
			int validCount=0;
			int validRow=-1;
			for(int r = 0; r < rows;r++) {
				if(col<data[r].length&& data[r][col] > 0) {
					validCount++;
					validRow=r;
				}
				
			}
			if(validCount==0)continue;
			if(validCount==1) {
				bonus[validRow] += HIGHEST_BONUS;
				continue;
			}
				
			
			double highest = Double.NEGATIVE_INFINITY;
			double lowest = Double.POSITIVE_INFINITY;
		
			for(int r =0; r < rows;r++) {
				if(col < data[r].length) {
					double temp = data[r][col];
					if(temp > highest)highest=temp;
					if(temp < lowest)lowest = temp;
				}
			}
			for(int r =0;r<rows;r++) {
				if(col >= data[r].length) continue;
				
				double temp = data[r][col];
				if(temp <= 0) continue;
				
				if(temp==highest) {
					bonus[r]+=HIGHEST_BONUS;
				}
				else if(temp==lowest) {
					bonus[r]+=LOWEST_BONUS;
				}
				else {
					bonus[r]+=BONUS;
				}
			}
		}
		return bonus;
		
	}
	
	public static double calculateTotalHolidayBonus(double[][] data) {
		double[] bonus = calculateHolidayBonus(data);
		
		double amount = 0.0;
		for(int i = 0; i <bonus.length;i++) {
			amount+=bonus[i];
		}
		return amount;
	}
	
	
}
