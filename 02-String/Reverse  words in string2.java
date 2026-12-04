
class Solution {
    public String reverseWords(String s) {

        StringBuilder sb= new StringBuilder(s.length());
        
        String [] words= s.split("\\s+");
        for(int i=0;i<words.length;i++){
             StringBuilder temp= new StringBuilder(words[i]);
           
            
            temp.reverse();
            sb.append(temp);
            if(i<words.length-1){
                sb.append(" ");

            }
            
        }
        return sb.toString();
    }
    
}
