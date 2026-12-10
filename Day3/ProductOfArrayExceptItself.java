public class ProductOfArrayExceptItself {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int n =arr.length;
   
        int[] product = new int[n];

        for(int k=0; k < n; k++){
            int allproduct = 1;
           

            for(int i = 0; i<n; i++){
                if(k!=i){
                    allproduct=allproduct*arr[i];

                }
            }
            product[k] = allproduct;
        }
        
        for(int num : product){
            System.out.println(num+"");
        }

    }
}
