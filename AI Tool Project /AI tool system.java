import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.regex.Pattern;

public class AIToolSystem {

    // -------- Python REPL Equivalent (Math Tool) --------
    public static String mathTool(String expression) {
        try {
            // Very simple math handling
            if (expression.contains("*")) {
                String[] parts = expression.split("\\*");
                int result = Integer.parseInt(parts[0].trim()) 
                           * Integer.parseInt(parts[1].trim());
                return "Math Result: " + result;
            }
            else if (expression.contains("+")) {
                String[] parts = expression.split("\\+");
                int result = Integer.parseInt(parts[0].trim()) 
                           + Integer.parseInt(parts[1].trim());
                return "Math Result: " + result;
            }
            else if (expression.contains("-")) {
                String[] parts = expression.split("-");
                int result = Integer.parseInt(parts[0].trim()) 
                           - Integer.parseInt(parts[1].trim());
                return "Math Result: " + result;
            }
            else if (expression.contains("/")) {
                String[] parts = expression.split("/");
                int result = Integer.parseInt(parts[0].trim()) 
                           / Integer.parseInt(parts[1].trim());
                return "Math Result: " + result;
            }
            else {
                return "Unsupported math operation.";
            }
        } catch (Exception e) {
            return "Error in math expression.";
        }
    }

    // -------- Filesystem Tool --------
    public static String fileSystemTool(String filename) {
        try {
            File file = new File(filename);
            Scanner fileReader = new Scanner(file);
            StringBuilder content = new StringBuilder();

            while (fileReader.hasNextLine()) {
                content.append(fileReader.nextLine()).append("\n");
            }

            fileReader.close();
            return content.toString();
        } catch (FileNotFoundException e) {
            return "File not found.";
        }
    }

    // -------- Model Logic --------
    public static String model(String userInput) {

        if (userInput.startsWith("read ")) {
            String filename = userInput.substring(5);
            return fileSystemTool(filename);
        }

        // Check if input contains numbers
        if (Pattern.compile("\\d").matcher(userInput).find()) {
            return mathTool(userInput);
        }

        return "Normal response from model.";
    }

    // -------- Main Method --------
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your question: ");
        String userInput = scanner.nextLine();

        String output = model(userInput);

        System.out.println("Output: " + output);

        scanner.close();
    }
}