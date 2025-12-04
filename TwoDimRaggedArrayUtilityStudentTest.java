import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.Test;

class TwoDimRaggedArrayUtilityStudentTest {

	private double[][] data1 = {{1,2,3},{4,5},{6,7,8,9}};
	@Test
	void TestGetRowTotal() {
		assertEquals(6.0,TwoDimRaggedArrayUtility.getRowTotal(data1, 0),0.001);
		
	}
	@Test
	void TestGetColumnTotal() {
		assertEquals(11.0,TwoDimRaggedArrayUtility.getColumnTotal(data1, 0),0.001);
		
	}
	 @Test
	    public void testGetHighestInRow() {
	        assertEquals(3.0, TwoDimRaggedArrayUtility.getHighestInRow(data1, 0), 0.001);
	    }

	    @Test
	    public void testGetLowestInRow() {
	        assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInRow(data1, 0), 0.001);
	    }

	    @Test
	    public void testGetHighestInRowIndex() {
	        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInRowIndex(data1, 0));
	    }

	    @Test
	    public void testGetLowestInRowIndex() {
	        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInRowIndex(data1, 0));
	    }

	    @Test
	    public void testGetHighestInColumn() {
	        assertEquals(6.0, TwoDimRaggedArrayUtility.getHighestInColumn(data1, 0), 0.001);
	    }

	    @Test
	    public void testGetLowestInColumn() {
	        assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInColumn(data1, 0), 0.001);
	    }

	    @Test
	    public void testGetHighestInColumnIndex() {
	        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInColumnIndex(data1, 0));
	    }

	    @Test
	    public void testGetLowestInColumnIndex() {
	        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInColumnIndex(data1, 0));
	    }

	    @Test
	    public void testGetHighestInArray() {
	        assertEquals(9.0, TwoDimRaggedArrayUtility.getHighestInArray(data1), 0.001);
	    }

	    @Test
	    public void testGetLowestInArray() {
	        assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInArray(data1), 0.001);
	    }

	    @Test
	    public void testGetTotal() {
	        assertEquals(45.0, TwoDimRaggedArrayUtility.getTotal(data1), 0.001);
	        
	    }

	    @Test
	    public void testGetAverage() {
	        assertEquals(45.0 / 9, TwoDimRaggedArrayUtility.getAverage(data1), 0.001);
	    }

	    @Test
	    public void testReadAndWriteFile() throws IOException {
	        // create temp file
	        File tempFile = new File("tempSales.txt");
	        TwoDimRaggedArrayUtility.writeToFile(data1, tempFile);

	        double[][] readData = TwoDimRaggedArrayUtility.readFile(tempFile);

	        assertEquals(data1.length, readData.length);
	        for (int i = 0; i < data1.length; i++) {
	            assertEquals(data1[i].length, readData[i].length);
	            for (int j = 0; j < data1[i].length; j++) {
	                assertEquals(data1[i][j], readData[i][j], 0.001);
	            }
	        }

	        // delete temp file
	        tempFile.delete();
	    }
	
}
