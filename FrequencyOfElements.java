class FrequencyOfElements {
    public static void main(String[] args) {

        int[] a = {1, 2, 3, 2, 1, 4, 1};
        boolean[] v = new boolean[a.length];

        for (int i = 0; i < a.length; i++) {

            if (v[i] == true)
                continue;

            int count = 1;

            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                    v[j] = true;
                }
            }

            System.out.println(a[i] + " -> " + count);
        }
    }
}
