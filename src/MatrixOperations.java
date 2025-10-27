import java.util.Random;

class MatrixOperations {
    public static void main(String[] args) {
        // Створення та ініціалізація матриці 4x4
        int[][] matrix = new int[4][4];
        Random random = new Random();
        // Заповнення матриці випадковими числами від 1 до 50
        System.out.println(" matrix 4x4:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                matrix[i][j] = random.nextInt(50) + 1;
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
        // Обчислення сум парних та непарних рядків
        int sumEvenRows = 0;
        int sumOddRows = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (i % 2 == 0) {
                    sumEvenRows += matrix[i][j];
                } else {
                    sumOddRows += matrix[i][j];
                }
            }
        }
        // Обчислення добутків парних та непарних стовпців
        long multiplicationEvenColumns = 1L;
        long multiplicationOddColumns = 1L;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (j % 2 == 0) {
                    multiplicationEvenColumns *= matrix[i][j];
                } else {
                    multiplicationOddColumns *= matrix[i][j];
                }
            }
        }
        // Виведення результатів
        System.out.println("\n results:");
        System.out.println("Sum of even rows (0, 2): " + sumEvenRows);
        System.out.println("Sum of odd rows (1, 3): " + sumOddRows);
        System.out.println("Result of multiplication even columns (0, 2): " + multiplicationEvenColumns);
        System.out.println("Result of multiplication odd columns (1, 3): " + multiplicationOddColumns);
        // Перевірка на магічний квадрат
        System.out.println("\nChecking for a magic square:");
        checkMagicSquare(matrix);
    }
    // Метод для перевірки, чи є матриця магічним квадратом
    public static void checkMagicSquare(int[][] matrix) {
        // Обчислення суми головної діагоналі (еталонна сума)
        int magicSum = 0;
        for (int i = 0; i < 4; i++) {
            magicSum += matrix[i][i];
        }
        boolean isMagicSquare = true;
        // Перевірка суми побічної діагоналі
        int secondaryDiagonalSum = 0;
        for (int i = 0; i < 4; i++) {
            secondaryDiagonalSum += matrix[i][3 - i];
        }
        if (secondaryDiagonalSum != magicSum) {
            isMagicSquare = false;
        }
        // Перевірка сум рядків
        for (int i = 0; i < 4; i++) {
            int rowSum = 0;
            for (int j = 0; j < 4; j++) {
                rowSum += matrix[i][j];
            }
            if (rowSum != magicSum) {
                isMagicSquare = false;
                break;
            }
        }
        // Перевірка сум стовпців
        for (int j = 0; j < 4; j++) {
            int columnSum = 0;
            for (int i = 0; i < 4; i++) {
                columnSum += matrix[i][j];
            }
            if (columnSum != magicSum) {
                isMagicSquare = false;
                break;
            }
        }
        if (isMagicSquare) {
            System.out.println("The matrix is a magic square! The sum = " + magicSum);
        } else {
            System.out.println("The matrix is NOT a magic square.");
        }
    }
}