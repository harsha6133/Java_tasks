import java.util.Arrays;

public class revword {
    public static void main(String[] args) {
        String str="Hello World";
        String[] words=str.split(" ");
        String[] revwords=new String[words.length];
        for(int i=0;i<words.length;i++){
            String rev="";
            for(int j=words[i].length()-1;j>=0;j--){
                rev+=words[i].charAt(j);
            }
            revwords[i]=rev;
        }
        System.out.println(Arrays.toString(revwords));
    }
    
}
