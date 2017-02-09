package com.xored.xsp.model.cell;

public class Cell {
	private CellValue mValue;
	
	public Cell() {
	}
	
	public Cell(CellAddress address) {
	}
	
	public Cell(CellType type, String value) {
		mValue = new CellValue(type, value);
	}
	
	public Cell(CellType type, CellAddress address) {
		this(address);
		mValue = new CellValue(type);
	}

	public Cell(CellType type, CellAddress address, String value) {
		this(address);
		mValue = new CellValue(type, value);
	}

	public String getValue(){
		return mValue.getValue();
	}
}
