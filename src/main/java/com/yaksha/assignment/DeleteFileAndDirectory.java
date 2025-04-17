package com.yaksha.assignment;

import java.io.File;

public class DeleteFileAndDirectory {

	public static void main(String[] args) {
		// **Create a file instance for file deletion**
		File file = new File("deleteFile.txt");

		// Check if the file exists
		if (file.exists()) {
			// **Delete the file**
			if (file.delete()) {
				System.out.println("File deleted successfully: " + file.getName());
			} else {
				System.out.println("Failed to delete the file.");
			}
		} else {
			System.out.println("File does not exist.");
		}

		// **Create a directory instance for directory deletion**
		File directory = new File("deleteDirectory");

		// Check if the directory exists and is indeed a directory
		if (directory.exists() && directory.isDirectory()) {
			// **Delete the directory**
			if (directory.delete()) {
				System.out.println("Directory deleted successfully: " + directory.getName());
			} else {
				System.out.println("Failed to delete the directory.");
			}
		} else {
			System.out.println("Directory does not exist or is not a directory.");
		}
	}
}
