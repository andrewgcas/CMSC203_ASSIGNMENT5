import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class HolidayBonusStudentTest {
	private double[][] data1 ={{500,1000,2000},{0,1500},{2500,3000,3500}} ;
	private double[][] data2 = {{-100,0,400},{200,0},{0,1000,0,500}};
	@Test
	public void testCalculateHolidayBonusData() {
		double[] bonus = HolidayBonus.calculateHolidayBonus(data1);
		
		assertEquals(4000.0,bonus[0],0.001);
		assertEquals(2000.0,bonus[1],0.0001);
		assertEquals(15000.0,bonus[2],0.0001);
	}
	@Test
	public void testCalculateHolidayBonusData2() {
		double[] bonus = HolidayBonus.calculateHolidayBonus(data2);
		
		assertEquals(5000.0,bonus[0],0.001);
		assertEquals(5000.0,bonus[1],0.001);
		assertEquals(10000.0,bonus[2],0.001);
	}
	@Test
	public void testCalculateTotalHolidayBonus() {
		double total1 = HolidayBonus.calculateTotalHolidayBonus(data1);
		double total2 = HolidayBonus.calculateTotalHolidayBonus(data2);
		
		assertEquals(21000.0,total1,0.0001);
		assertEquals(20000.0,total2,0.0001);
	}
}
