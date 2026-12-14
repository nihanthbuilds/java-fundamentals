import java.util.*;
public class WordDetector {
    public static void main(String[] args) {
        int count = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the sentence: ");
        String sentence = sc.nextLine();
        String[] words = sentence.split(" ");
        for(int i = 0; i < words.length; i++){
            int frequency = 0;
            boolean checked = false;
            for(int j = 0; j < i; j++){
                if(words[i].equals(words[j])){
                    checked = true;
                    break;
                }
            }
            if(!checked){
                for(int x = 0; x < words.length; x++){
                    if(words[i].equals(words[x])){
                        frequency++;
                    }
                }
            
                if(frequency > 1){
                    System.out.println("the duplicte is: "+words[i]);
                    count++;
                }
            }
        }
        System.out.println("number of duplicates is: "+count);
        System.out.println("The string is: "+sentence);
        sc.close();
    }  
}
