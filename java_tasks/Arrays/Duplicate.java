
public class Duplicate {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,1,2,3,4,6,1,7,2};
        boolean[] visited=new boolean[arr.length];
        System.out.println("Duplicate Numbers ");
        for(int i=0;i<arr.length;i++){
            if(visited[i])continue;

            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    visited[i]=true;
                    visited[j]=true;
                }
            }

            if(visited[i]){
                System.out.println(arr[i]);
            }
        }

    }
    
}
