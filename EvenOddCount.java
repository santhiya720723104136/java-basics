class EvenOddCount {
    public static void main (String[] args){
        int[] a = { 5, 9, 3, 4, 1};
        int count = 0;
        for(int i = 0; i < a.length; i++){
            
            if (a[i] % 2 != 0){
                count ++;
                
            }
                
            
        }
        System.out.print("Odd count = " + count);

         int count1 = 0;
        for(int i = 0; i < a.length; i++){
            
            if (a[i] % 2 == 0){
                count1 ++;
                
            }
                
            
        }
        System.out.println("\nEven count = " + count1);

    }
}