public class MergeWithoutSet {
    public static void main(String[] args) {
        int[] A = {1, 2, 3, 4};
        int[] B = {3, 4, 5};

        int[] C = new int[A.length + B.length];  // temporary merged array
        int k = 0;

        // Copy A
        for (int i = 0; i < A.length; i++) {
            C[k++] = A[i];
        }

        // Copy B
        for (int i = 0; i < B.length; i++) {
            C[k++] = B[i];
        }

        // Remove duplicates manually
        int[] result = new int[C.length];
        int r = 0;

        for (int i = 0; i < k; i++) {
            boolean isDuplicate = false;

            // check if C[i] already exists in result[]
            for (int j = 0; j < r; j++) {
                if (C[i] == result[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                result[r++] = C[i];
            }
        }

        // Print result
        System.out.print("{");
        for (int i = 0; i < r; i++) {
            System.out.print(result[i]);
            if (i < r - 1) System.out.print(",");
        }
        System.out.print("}");
    }
}
