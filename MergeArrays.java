class MergeArrays {
    public static void main(String[] args) {

        int[] a = {0, 1, 7, 3};
        int[] b = {4, 5, 8, 2};

        int[] c = new int[a.length + b.length];

        int k = 0;
        for (int i = 0; i < a.length; i++) {
            c[k] = a[i];
            k++;
        }
        for (int i = 0; i < b.length; i++) {
            c[k] = b[i];
            k++;
        }

        System.out.print("The merged array is: ");
        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i] + " ");
        }
    }
}
