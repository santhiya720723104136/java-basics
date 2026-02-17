class UniqueElements1 {
    public static void main(String[] args) {

        int[] a = {1, 2, 3, 2, 1, 4, 1};

        boolean[] v = new boolean[a.length];

        System.out.print("Unique elements are: ");

        for (int i = 0; i < a.length; i++) {

            if (v[i] == true)
                continue;

            int c1 = 0;   // frequency of current element

            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    c1++;
                    v[j] = true;
                }
            }

            if (c1 == 0) {   // UNIQUE condition
                System.out.print(a[i] + " ");
            }
        }
    }
}
