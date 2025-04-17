package testutils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;

public class AutoGrader {

	// Test if the code correctly implements file and directory deletion operations
	public boolean testDeleteFileAndDirectory(String filePath) throws IOException {
		System.out.println("Starting testDeleteFileAndDirectory with file: " + filePath);

		File participantFile = new File(filePath); // Path to participant's file
		if (!participantFile.exists()) {
			System.out.println("File does not exist at path: " + filePath);
			return false;
		}

		FileInputStream fileInputStream = new FileInputStream(participantFile);
		JavaParser javaParser = new JavaParser();
		CompilationUnit cu;
		try {
			cu = javaParser.parse(fileInputStream).getResult()
					.orElseThrow(() -> new IOException("Failed to parse the Java file"));
		} catch (IOException e) {
			System.out.println("Error parsing the file: " + e.getMessage());
			throw e;
		}

		System.out.println("Parsed the Java file successfully.");

		// Flags to check presence and calls of specific methods
		boolean hasMainMethod = false;
		boolean calledDeleteFile = false;
		boolean calledDeleteDirectory = false;

		// Check for method declarations
		for (MethodDeclaration method : cu.findAll(MethodDeclaration.class)) {
			String methodName = method.getNameAsString();
			// Check for the presence of the main method
			if (methodName.equals("main")) {
				hasMainMethod = true;
			}
		}

		// Check for method calls related to file and directory deletion
		for (MethodCallExpr methodCall : cu.findAll(MethodCallExpr.class)) {
			String methodName = methodCall.getNameAsString();
			if (methodName.equals("delete")) {
				if (methodCall.getScope().isPresent() && methodCall.getScope().get().toString().contains("file")) {
					calledDeleteFile = true;
				} else if (methodCall.getScope().isPresent()
						&& methodCall.getScope().get().toString().contains("directory")) {
					calledDeleteDirectory = true;
				}
			}
		}

		// Log method presence and calls
		System.out.println("Method 'main' is " + (hasMainMethod ? "present" : "NOT present"));
		System.out.println("Method 'delete' (for file) is " + (calledDeleteFile ? "called" : "NOT called"));
		System.out.println("Method 'delete' (for directory) is " + (calledDeleteDirectory ? "called" : "NOT called"));

		// Final result
		boolean result = hasMainMethod && calledDeleteFile && calledDeleteDirectory;

		System.out.println("Test result: " + result);
		return result;
	}
}
