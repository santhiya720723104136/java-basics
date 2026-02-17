class Leaders1Loop{
    public static void main (String[] args){
       int[] a = {4, 9, 8, 17, 6, 5};
        System.out.println("Leaders are : ");
        int max = a[a.length - 1];
        for (int i = a.length - 2; i >= 0; i --){
            if (a[i] > max){
                System.out.println(a[i] + " ");
                max = a[i];
            }
        }
    }
}