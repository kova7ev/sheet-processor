package com.xored.xsp.model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import com.xored.xsp.exception.FileNotFoundParserException;
import com.xored.xsp.exception.InvalidFileFormatParserException;
import com.xored.xsp.exception.RuntimeParserException;
import com.xored.xsp.model.cell.Cell;
import com.xored.xsp.model.cell.CellAddress;
import com.xored.xsp.model.cell.CellType;

public class Parser {
	private String mRowDelimiter;
	private String mColumnDelimiter;
	private File mFile;
	
	public Parser(){
		mRowDelimiter = "\t";
		mColumnDelimiter = "\n";
	}
	
	public Parser(File file) {
		mFile = file;
	}

	public void setRowDelimiter(String delimiter){
		mRowDelimiter = delimiter;
	}
	
	public void setColumnDelimiter(String delimiter){
		mColumnDelimiter = delimiter;
	}

	public Sheet parse() throws FileNotFoundParserException, RuntimeParserException, InvalidFileFormatParserException {
		try {
			return parseInternal(mFile);
		} catch (FileNotFoundException ex){
			throw new FileNotFoundParserException("File not found. Please pass file to method invoke Parser.parse(file).");
		} catch (IOException ex){
			throw new RuntimeParserException("Can't read file.");
		}
	}
	
	private Sheet parseInternal(File file) throws IOException, InvalidFileFormatParserException{
		BufferedReader br = new BufferedReader(new FileReader(file));
		
		try {
		    StringBuilder sb = new StringBuilder();
		    String line = br.readLine();

		    while (line != null) {
		        sb.append(line);
		        sb.append(System.lineSeparator());
		        line = br.readLine();
		    }
		    
		    String content = sb.toString();
		    String[] rows = content.split(mRowDelimiter);
		    
		    if (rows.length == 0){
		    	throw new InvalidFileFormatParserException("Input file is empty ot incorrect.");
		    }
		    
		    String header = rows[0];
		    String[] dimentions = header.split(mColumnDelimiter);
		    
		    int height = Integer.parseInt(dimentions[0]);
		    int width = Integer.parseInt(dimentions[1]);
		    
		    Sheet sheet = new Sheet(height, width);
		    
		    int currentRow = 1;
		    int currentColumn = 1;
		    
		    for (int i = 1; i < rows.length; i++){
		    	String row = rows[i];
		    	String[] terms = row.split(mColumnDelimiter);
		    	
		    	for (String term : terms){
		    		Cell cell;
		    		
		    		if (term == null || term.isEmpty()){
		    			cell = new Cell(CellType.Nothing, new CellAddress(currentColumn, currentRow));
		    		} else if (term.startsWith("\'")){
		    			cell = new Cell(CellType.Text, new CellAddress(currentColumn, currentRow), term);
		    		} else if (term.startsWith("=")){
		    			cell = new Cell(CellType.Expression, new CellAddress(currentColumn, currentRow), term);
		    		} else {
		    			cell = new Cell(CellType.Number, new CellAddress(currentColumn, currentRow), term);
		    		}
		    		
		    		sheet.Set(currentRow-1, currentColumn-1, cell);
		    		currentColumn++;
		    	}
		    	
		    	currentRow++;
		    	currentColumn = 1;
		    }
		    
		    return sheet;
		} 
		finally {
		    br.close();
		}
	}
}
