
public class Largestandsmallest {
    public static void main(String[] args) {
        int[] arr={1,-2,3,45,5};

        int largest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;

        for(int i:arr){
            if(i>largest){
                largest=i;
            }
            if(i<smallest){
                smallest=i;
            }
        }
        System.out.println("Largest num : "+largest);
        System.out.println("Smallest num : "+smallest);
        
    }
    
}
