class UniqueElements{
    public static void main (String[] args){
        int[] a = {1, 3, 2, 1, 5, 6};
       
        System.out.print("The unique elements are ");
        for (int i = 0; i < a.length; i++){
             int count = 0;
            for (int j = 0; j < a.length; j++){
                if (a[i] == a[j]){
                    count ++;
                }
                
            }
            if (count == 1)
            System.out.print(a[i] + " ");
           
        }
        
    }
}