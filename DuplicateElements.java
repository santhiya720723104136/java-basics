class DuplicateElements{
    public static void main (String[] arge){
        int[] a = {1, 2, 3, 2, 1, 4, 1};
        int count = 0;
        for (int i = 0; i < a.length; i++){
            for (int j = i + 1; j < a.length; j++){
                if (a[i] == a[j]){
                    count ++;
                }
            }
           
        }
         System.out.print("Count of duplicate elements : " + count);
    }
}