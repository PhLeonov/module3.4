package academy.tochkavhoda.introduction;

public class ZeroSteps4 {

    public int min(int[][] matrix) {
        if (matrix.length == 0)
            return Integer.MAX_VALUE;

        int min = Integer.MAX_VALUE;
        for (int[] row : matrix) {
            for (int element : row) {
                if (element < min) {
                    min = element;
                }
            }
        }
        return min;
    }

    public int max(int[][] matrix) {
        if (matrix.length == 0)
            return Integer.MIN_VALUE;

        int max = Integer.MIN_VALUE;
        for (int[] row : matrix) {
            for (int element : row) {
                if (element > max) {
                    max = element;
                }
            }
        }
        return max;
    }

    public boolean find(int[][] matrix, int value) {
        for (int[] row : matrix) {
            for (int element : row) {
                if (element == value) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isSortedDescendant(int[][] matrix) {
        for (int[] row : matrix) {
            for (int i = 0; i < row.length - 1; i++) {
                if (row[i] <= row[i + 1]) {
                    return false;
                }
            }
        }
        return true;
    }

    public int hasNoZeroRows(int[][] matrix) {
        int count = 0;
        for (int[] row : matrix) {
            boolean hasZero = false;
            for (int element : row) {
                if (element == 0) {
                    hasZero = true;
                    break;
                }
            }
            if (!hasZero) {
                count++;
            }
        }
        return count;
    }

    public boolean hasFullZeroRow(int[][] matrix) {
        for (int[] row : matrix) {
            if (row.length == 0)
                continue; // пустая строка не считается нулевой

            boolean allZero = true;
            for (int element : row) {
                if (element != 0) {
                    allZero = false;
                    break;
                }
            }
            if (allZero) {
                return true;
            }
        }
        return false;
    }

    public boolean isSymmetric(int[][] matrix) {
        // Проверяем что матрица квадратная
        int n = matrix.length;
        for (int[] row : matrix) {
            if (row.length != n) {
                return false;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (matrix[i][j] != matrix[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public int mainDiagonalMax(int[][] matrix) {
        if (matrix.length == 0)
            return Integer.MIN_VALUE;

        int max = Integer.MIN_VALUE;
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            // Проверяем что строка достаточно длинная
            if (matrix[i].length > i) {
                if (matrix[i][i] > max) {
                    max = matrix[i][i];
                }
            }
        }
        return max;
    }

    public int mainDiagonalPositivesSum(int[][] matrix) {
        int sum = 0;
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            if (matrix[i].length > i && matrix[i][i] > 0) {
                sum += matrix[i][i];
            }
        }
        return sum;
    }

    public int secondaryDiagonalMax(int[][] matrix) {
        if (matrix.length == 0)
            return Integer.MIN_VALUE;

        int max = Integer.MIN_VALUE;
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            int j = n - 1 - i;
            // Проверяем что строка достаточно длинная
            if (matrix[i].length > j) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
        }
        return max;
    }

    public int secondaryDiagonalPositivesSum(int[][] matrix) {
        int sum = 0;
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            int j = n - 1 - i;
            if (matrix[i].length > j && matrix[i][j] > 0) {
                sum += matrix[i][j];
            }
        }
        return sum;
    }

    public int[][] matrixSum(int[][] matrix1, int[][] matrix2) {
        int rows = Math.max(matrix1.length, matrix2.length);
        int[][] result = new int[rows][];

        for (int i = 0; i < rows; i++) {
            int cols = 0;
            if (i < matrix1.length && i < matrix2.length) {
                cols = Math.max(matrix1[i].length, matrix2[i].length);
            } else if (i < matrix1.length) {
                cols = matrix1[i].length;
            } else {
                cols = matrix2[i].length;
            }

            result[i] = new int[cols];
            for (int j = 0; j < cols; j++) {
                int val1 = (i < matrix1.length && j < matrix1[i].length) ? matrix1[i][j] : 0;
                int val2 = (i < matrix2.length && j < matrix2[i].length) ? matrix2[i][j] : 0;
                result[i][j] = val1 + val2;
            }
        }
        return result;
    }

    public void transpose(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                // Проверяем что оба элемента существуют
                if (matrix[i].length > j && matrix[j].length > i) {
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[j][i];
                    matrix[j][i] = temp;
                }
            }
        }
    }

    public void interchange(int[][] matrix) {
        for (int i = 0; i < matrix.length - 1; i += 2) {
            int[] temp = matrix[i];
            matrix[i] = matrix[i + 1];
            matrix[i + 1] = temp;
        }
    }

    public int[] toLinearByRow(int[][] matrix) {
        // Сначала подсчитаем общее количество элементов
        int totalElements = 0;
        for (int[] row : matrix) {
            totalElements += row.length;
        }

        // Создаем результирующий массив
        int[] result = new int[totalElements];
        int index = 0;

        for (int[] row : matrix) {
            for (int element : row) {
                result[index++] = element;
            }
        }
        return result;
    }

    public int[] toLinearByColumn(int[][] matrix) {
        // Находим максимальную длину строки
        int maxCols = 0;
        for (int[] row : matrix) {
            if (row.length > maxCols) {
                maxCols = row.length;
            }
        }

        // Создаем результирующий массив
        int totalElements = matrix.length * maxCols;
        int[] result = new int[totalElements];
        int index = 0;

        for (int j = 0; j < maxCols; j++) {
            for (int i = 0; i < matrix.length; i++) {
                if (j < matrix[i].length) {
                    result[index++] = matrix[i][j];
                }
            }
        }
        return result;
    }

    public int[] toLinearByRowUpperTriangle(int[][] matrix) {
        int n = matrix.length;
        // Подсчитываем количество элементов в верхнем треугольнике
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < matrix[i].length; j++) {
                count++;
            }
        }

        int[] result = new int[count];
        int index = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < matrix[i].length; j++) {
                result[index++] = matrix[i][j];
            }
        }
        return result;
    }

    public int sumUntilNotFoundInRow(int[][] matrix, int barrier) {
        int sum = 0;
        for (int[] row : matrix) {
            for (int element : row) {
                if (element == barrier) {
                    break;
                }
                sum += element;
            }
        }
        return sum;
    }

    public int sumUntilNotFound(int[][] matrix, int barrier) {
        int sum = 0;
        for (int[] row : matrix) {
            for (int element : row) {
                if (element == barrier) {
                    return sum;
                }
                sum += element;
            }
        }
        return sum;
    }
}