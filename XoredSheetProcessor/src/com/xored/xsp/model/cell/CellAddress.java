package com.xored.xsp.model.cell;

import com.xored.xsp.exception.InvalidCellAddressException;
import com.xored.xsp.tree.Cloneable;

//A1, F2

public class CellAddress implements Cloneable {
	private int mColumnIndex;
	private int mRowIndex;

	public CellAddress(int columnIndex, int rowIndex) {
		mColumnIndex = columnIndex;
		mRowIndex = rowIndex;
	}

	public CellAddress(String address) throws Exception {
		if (address.length() != 2) {
			throw new InvalidCellAddressException("Invalid cell address");
		}

		try {
			int row = Integer.parseInt(address.substring(1, 2));
			char column = address.charAt(0);

			mColumnIndex = column - (int) 'A';
			mRowIndex = row;
		} catch (NumberFormatException e) {
			throw new InvalidCellAddressException("Invalid cell address");
		}
	}

	public int getRowIndex() {
		return mRowIndex;
	}

	public int getColumnIndex() {
		return mColumnIndex;
	}

	public String getAddress() {
		return String.format("%s%d", (char) ('A' + mColumnIndex), mRowIndex);
	}

	@Override
	public boolean equals(Object obj) {
		CellAddress addr = (CellAddress) obj;

		if (addr == null || mRowIndex != addr.mRowIndex || mColumnIndex != addr.mColumnIndex) {
			return false;
		}

		return true;
	}
	
	@Override
	public Object clone() {
		CellAddress address = null;
		
		try {
			address = new CellAddress(getAddress());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return address;
	}
}