class Solution {
    public String reverseWords(String s) {
    
        String [] words=s.trim().split("\\s+");

        StringBuilder sb=new StringBuilder();
        for(int i=words.length-1;i>=0;i--){
            sb.append(words[i]);
            if(i>0){
                sb.append(" ");
            }
        }
        String result=sb.toString();
        return result;
        
    }
}



class Solution {
    public String reverseString(String s) {

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }
}
