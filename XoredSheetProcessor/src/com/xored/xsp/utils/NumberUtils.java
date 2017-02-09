package com.xored.xsp.utils;

public class NumberUtils {
	public static boolean isNumeric(String text) {
		try {
			int value = Integer.parseInt(text);
		} catch (NumberFormatException nfe) {
			return false;
		}
		return true;
	}
}