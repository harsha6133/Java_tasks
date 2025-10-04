
public class MostRepeat {
    public static void main(String[] args) {
        String str="Harshaaaa";

        int[] freq=new int[256];
        for(int i=0;i<str.length();i++){
            freq[str.charAt(i)]++;
        }

        int maxcount=0;
        char maxchar='0';

        for(int i=0;i<str.length();i++){
            
            if(freq[str.charAt(i)]>maxcount){
                maxcount=freq[str.charAt(i)];
                maxchar=str.charAt(i);
            }
        }

        System.out.println("Most repeated Char : "+maxchar+" : "+maxcount);

    }
    
}
