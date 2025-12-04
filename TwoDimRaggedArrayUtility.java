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


import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.PrintWriter;

public class TwoDimRaggedArrayUtility extends Object{
	
	private static final int MAX_ROW= 10;
	private static final int MAX_COL=10;
	
	public static double getAverage(double[][] data) {
		double total=0.0;
		double count = 0.0;
		for(int row = 0; row < data.length;row++) {
			for(int col = 0; col < data[row].length;col++) {
				total+= data[row][col];
				count++;
			}
		}
		if(count == 0) {
			return 0.0;
		}
		else {
			return total/count;
		}
		
		
	}
	
	public static double getColumnTotal(double[][] data,int col) {
		double sum = 0.0;
		for(int row = 0; row < data.length;row++) {
			if(col < data[row].length) {
				sum+= data[row][col];
			}
		}
		return sum;
	}
	
	public static double getHighestInArray(double[][] data) {
		double highest = data[0][0];
		for(int row =0;row<data.length;row++) {
			for(int col = 0; col<data[row].length;col++) {
				if(highest < data[row][col]) {
					highest = data[row][col];
				}
			}
		}
		return highest;
	}
	
	public static double getHighestInColumn(double[][] data,int col) {
		double highest = Double.NEGATIVE_INFINITY;
		for(int r = 0; r<data.length;r++) {
			if(col < data[r].length) {
				if(highest<data[r][col]) {
					highest = data[r][col];
			}
			
			}
		}
		return highest;
	}
	
	public static int getHighestInColumnIndex(double[][] data, int col) {
		double highest = Double.NEGATIVE_INFINITY;
		int index = 0;
		for(int r = 0; r<data.length;r++) {
			if(highest<data[r][col]) {
				highest = data[r][col];
				index = r;
			}
		}
		return index;
	}
	
	public static double getHighestInRow(double[][] data, int row) {
		double highest = Double.NEGATIVE_INFINITY;
		for(int col = 0; col< data[row].length;col++) {
			if(highest < data[row][col]) {
				highest = data[row][col];
			}
		}
		return highest;
	}
	
	public static int getHighestInRowIndex(double[][] data, int row) {
		double highest = Double.NEGATIVE_INFINITY;
		int index = 0;
		for(int col = 0; col< data[row].length;col++) {
			if(highest < data[row][col]) {
				highest = data[row][col];
				index = col;
			}
		}
		return index;
	}
	
	public static double getLowestInArray(double[][] data) {
		double lowest = Double.POSITIVE_INFINITY;
		for(int r = 0; r < data.length;r++) {
			for(int c = 0; c < data[r].length;c++) {
				if(lowest > data[r][c]) {
					lowest = data[r][c];
				}
			}
		}
		return lowest;
	}
	
	public static double getLowestInColumn(double[][] data,int col) {
		double lowest = Double.POSITIVE_INFINITY;
		for(int r = 0; r<data.length;r++) {
			if(col <data[r].length)
			{
				if(lowest > data[r][col]) {
					lowest = data[r][col];
			}
				
			}
		}
		return lowest;
	}
	
	public static int getLowestInColumnIndex(double[][] data, int col) {
		double lowest = Double.POSITIVE_INFINITY;
		int index=0;
		for(int r = 0; r<data.length;r++) {
			if(lowest > data[r][col]) {
				lowest = data[r][col];
				index = r;
			}
		}
		return index;
	}
	
	public static double getLowestInRow(double[][] data, int row) {
		double lowest = Double.POSITIVE_INFINITY;
		for(int c = 0; c < data[row].length;c++) {
			if(lowest > data[row][c]) {
				lowest = data[row][c];
			}
		}
		return lowest;
	}
	
	public static int getLowestInRowIndex(double[][] data,int row) {
		double lowest = Double.POSITIVE_INFINITY;
		int index =0;
		for(int c = 0; c < data[row].length;c++) {
			if(lowest > data[row][c]) {
				lowest = data[row][c];
				index = c;
			}
		}
		return index;
	}
	
	public static double getRowTotal(double[][] data, int row) {
		double sum = 0.0;
		for(int c = 0; c < data[row].length;c++) {
			sum+=data[row][c];
		}
		return sum;
	}
	
	public static double getTotal(double[][] data) {
		double total=0.0;
		for(int row = 0; row < data.length;row++) {
			for(int col = 0; col < data[row].length;col++) {
				total+= data[row][col];
			}
		}
			return total;
		
	}
	
	public static double[][] readFile(File file) throws FileNotFoundException{
		
		    Scanner input = new Scanner(file);

		    
		    ArrayList<double[]> rows = new ArrayList<>();

		    while (input.hasNextLine()) {
		        String line = input.nextLine().trim();

		        
		        if (line.isEmpty()) continue;

		        String[] parts = line.split(" ");
		        double[] row = new double[parts.length];

		        for (int i = 0; i < parts.length; i++) {
		            row[i] = Double.parseDouble(parts[i]);
		        }

		        rows.add(row);
		    }

		    input.close();

		    
		    return rows.toArray(new double[rows.size()][]);
		}

	
	
	public static void writeToFile(double[][] data, File outputFile) throws FileNotFoundException{
		
		PrintWriter writer = new PrintWriter(outputFile);
		for(int r = 0; r < data.length;r++) {
			for(int c = 0;c<data[r].length;c++) {
				writer.print(data[r][c]);
				
				if(c < data[r].length-1){
					writer.print(" ");
				}
			}
			if(r<data.length-1) {
				writer.println();
			}
			
		}
		writer.close();
	}
}
