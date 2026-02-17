class Leaders{
    public static void main(String[] args){
        int[] a = {5, 7, 9, 1, 2, 3, 4};
        System.out.print("Leaders are : ");
        for (int i = 0; i < a.length - 1; i ++){
            boolean isLeader = true;
            for (int j = i + 1; j < a.length; j ++){
                if (a[i] <= a[j]){
                    isLeader = false;
                    break;
                }
            }
            if (isLeader){
            System.out.print(a[i] + " ");
        }
        
        }
    }
}