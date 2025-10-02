package CS201LLab4Base;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to My 2-D ArrayList Processor!\n");

        Scanner stdInput = new Scanner(System.in);
        System.out.print("\nEnter which file to process (v(valid) or i(invalid): ");
        String inputType = stdInput.nextLine().toLowerCase();
        String inputFile;
        char type = inputType.charAt(0);

        if (type == 'v')
            inputFile = "dataValid.txt";
        else if (type == 'i')
            inputFile = "dataInvalid.txt";
        else {
            System.out.println("Entry is invalid - program ending");
            stdInput.close();
            return;
        }
        stdInput.close();

        try {
            Scanner input = new Scanner(new File(inputFile));

            while (input.hasNextLine()) {
                System.out.println("PROCESSING A SET OF MATRICES");

                String inputStr1 = input.hasNextLine() ? input.nextLine() : null;
                String inputStr2 = input.hasNextLine() ? input.nextLine() : null;

                ArrayList<ArrayList<Integer>> matrix1 = new ArrayList<>();
                ArrayList<ArrayList<Integer>> matrix2 = new ArrayList<>();

                boolean valid1 = false, valid2 = false;

                System.out.println("PROCESSING FIRST MATRIX");
                if (inputStr1 != null) {
                    valid1 = (verifyArrayList(inputStr1, matrix1) == 0);
                    if (valid1) {
                        printArrayList(matrix1);
                        processArrayList(matrix1);
                    }
                }

                System.out.println("PROCESSING SECOND MATRIX");
                if (inputStr2 != null) {
                    valid2 = (verifyArrayList(inputStr2, matrix2) == 0);
                    if (valid2) {
                        printArrayList(matrix2);
                        processArrayList(matrix2);
                    }
                }

                System.out.println("PROCESSING BOTH MATRICES");
                if (valid1 && valid2) {
                    addTwoMatrices(matrix1, matrix2);
                    multTwoMatrices(matrix1, matrix2);
                } else {
                    System.out.println("One or both of the matrices is invalid.");
                }
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + inputFile);
        }
    }

    public static int verifyArrayList(String inputLine, ArrayList<ArrayList<Integer>> arr1) {
        String[] tokens = inputLine.trim().split(" ");
        if (tokens.length < 2) {
            System.out.println("Matrix missing row/col values.");
            return -1;
        }

        int rows, cols;
        try {
            rows = Integer.parseInt(tokens[0]);
            cols = Integer.parseInt(tokens[1]);
        } catch (NumberFormatException e) {
            System.out.println("Matrix contains invalid row/col values.");
            return -1;
        }

        if (rows < 1 || rows > 5) {
            System.out.println("Row value out of range");
            return -1;
        }
        if (cols < 1 || cols > 5) {
            System.out.println("Col value out of range");
            return -1;
        }

        if (tokens.length - 2 < rows * cols) {
            System.out.println("Input does not contain enough data for Matrix.");
            return -1;
        }

        int index = 2;
        for (int i = 0; i < rows; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                String token = tokens[index++];
                if (!isBinary(token)) {
                    System.out.println("Input does not contain valid data for Matrix: " + token);
                    return -1;
                }
                row.add(Integer.parseInt(token));
            }
            arr1.add(row);
        }
        return 0;
    }

    public static void printArrayList(ArrayList<ArrayList<Integer>> arr1) {
        for (ArrayList<Integer> row : arr1) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void processArrayList(ArrayList<ArrayList<Integer>> arr1) {
        int rows = arr1.size();
        int cols = arr1.get(0).size();

        if (rows != cols) {
            System.out.println("Cannot determine reflexive/symmetric: Invalid dimensions.");
            return;
        }

        boolean reflexive = true, symmetric = true;

        for (int i = 0; i < rows; i++) {
            if (arr1.get(i).get(i) != 1) {
                reflexive = false;
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = i + 1; j < cols; j++) {
                if (!arr1.get(i).get(j).equals(arr1.get(j).get(i))) {
                    symmetric = false;
                }
            }
        }

        System.out.println(reflexive ? "This matrix is reflexive" : "This matrix is not reflexive");
        System.out.println(symmetric ? "This matrix is symmetric" : "This matrix is not symmetric");
    }

    public static void addTwoMatrices(ArrayList<ArrayList<Integer>> arr1, ArrayList<ArrayList<Integer>> arr2) {
        if (arr1.size() != arr2.size() || arr1.get(0).size() != arr2.get(0).size()) {
            System.out.println("Unable to add Matrices: size mismatch");
            return;
        }

        System.out.println("Matrices Sum");
        for (int i = 0; i < arr1.size(); i++) {
            for (int j = 0; j < arr1.get(0).size(); j++) {
                System.out.print((arr1.get(i).get(j) + arr2.get(i).get(j)) + " ");
            }
            System.out.println();
        }
    }

    public static void multTwoMatrices(ArrayList<ArrayList<Integer>> A, ArrayList<ArrayList<Integer>> B) {
        int rowsA = A.size(), colsA = A.get(0).size();
        int rowsB = B.size(), colsB = B.get(0).size();

        if (colsA != rowsB) {
            System.out.println("Unable to multiply Matrices: size mismatch");
            return;
        }

        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += A.get(i).get(k) * B.get(k).get(j);
                }
            }
        }

        System.out.println("Matrices Multiplied");
        for (int[] row : result) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static boolean isDigits(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!(Character.isDigit(str.charAt(i))))
                return false;
        }
        return true;
    }

    public static boolean isBinary(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!(str.charAt(i) == '0' || str.charAt(i) == '1'))
                return false;
        }
        return true;
    }
}
