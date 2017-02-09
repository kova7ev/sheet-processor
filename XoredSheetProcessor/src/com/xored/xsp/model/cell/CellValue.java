package com.xored.xsp.model.cell;

public class CellValue implements com.xored.xsp.tree.Cloneable{
	private String mValue;
	private CellType mType;

	public CellValue() {
	}
	
	public CellValue(CellType type) {
		mType = type;
	}
	
	public CellValue(CellType type, String value) {
		mValue = value;
		mType = type;
	}
	
	public String getValue(){
		return mValue;
	}
	
	public CellType getType(){
		return mType;
	}
	
	@Override
	public String toString() {
		return mValue;
	}
	
	@Override
	public Object clone() {
		CellValue value = new CellValue();
		value.mValue = mValue;
		value.mType = mType;
		
		return value;
	}

	@Override
	public boolean equals(Object obj) {
		CellValue value = (CellValue) obj;
		
		if (mValue != null && mValue.equals(value.mValue) && mType == value.mType){
			return true;
		}
		
		return false;
	}
}