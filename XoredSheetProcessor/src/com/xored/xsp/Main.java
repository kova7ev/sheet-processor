package com.xored.xsp;

import java.io.File;

import com.xored.xsp.exception.RuntimeParserException;
import com.xored.xsp.model.Sheet;

public class Main {
	private static boolean mVerbose;
	private static String mPathname;

	public static void main(String[] args) throws Exception {
		if (args.length < 2) {
			invalidProgramArguments();
		}

		for (int i = 0; i < args.length; i++) {
			String option = args[i];

			if (option.equals("--verbose")) {
				mVerbose = true;
			} else if (option.equals("-i")) {
				mPathname = args[i + 1];
				i++;
			}
		}

		if (mPathname == null) {
			invalidProgramArguments();
		}

		File file = new File(mPathname);

		if (!file.exists()) {
			invalidInputFile();
		}

		long time = System.currentTimeMillis();

		try {
			Sheet sheet = Sheet.read(file);
			long parseTime = System.currentTimeMillis() - time;

			time = System.currentTimeMillis();
			sheet.execute();
			long executionTime = System.currentTimeMillis() - time;

			if (mVerbose) {
				System.out.println();
				System.out.println(String.format("Parse time: %s ms", parseTime));
				System.out.println(String.format("Execution time: %s ms", executionTime));
			}
		} catch (RuntimeParserException e) {
			System.out.println("Invalid file format. Use xsp [--verbose] -i sample.xsp");
		}
	}

	private static void invalidProgramArguments() {
		System.out.println("Invalid arguments. Use xsp [--verbose] -i sample.xsp");
		System.exit(-1);
	}

	private static void invalidInputFile() {
		System.out.println("File not found. Use xsp [--verbose] -i sample.xsp");
		System.exit(-1);
	}
}