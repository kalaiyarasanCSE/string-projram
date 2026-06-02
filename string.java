class Solution {
    public int lengthOfLastWord(String s) {
        s=s.trim();
        int count=0;
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)!=' '){
                count++;
            }
            else{
                break;
            }

        }return count;
        
    }
}



class Solution {
    public int strStr(String haystack, String needle) {
        for(int i=0;i<=haystack.length()-needle.length();i++){
            if(haystack.charAt(i)==needle.charAt(0)){
                if(haystack.substring(i,i+needle.length()).equals(needle)){
                    return i;
                }
            }
        }return -1;
    }
}




class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String arr[]=s.split("\\s+");
        String news="";
for(int i=arr.length-1;i>=0;i--){
    news=news+arr[i];
    if(i>0){
        news=news+" ";
    }

}return news;
    }
}







class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        
    char ch1[]=s.toCharArray();
       char ch2[]=t.toCharArray();
       Arrays.sort(ch1);
       Arrays.sort(ch2);
       if(Arrays.equals(ch2,ch1)){
        return true;
       }
       return false;
        
    }
}



class Solution {
    public int firstUniqChar(String s) {
int arr[]=new int[26];
for(int i=0;i<s.length();i++){
              arr[s.charAt(i) - 'a']=arr[s.charAt(i) - 'a']+1;
}
for(int j=0;j<s.length();j++){
    if(arr[s.charAt(j)-'a']==1){
        return j;
    }
}return -1;
    }
}



class Solution {
    public String reverseVowels(String s) {
        int right=0;
        int left=s.length()-1;
        char arr[]=s.toCharArray();
            while(right<left){
                while(right<left && !vowel(arr[right]) ){
                right++;}
            
         
                while(right<left && !vowel(arr[left]) ){
                left--;
            }
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left--;
            right++;
            }
            String t="";
            for(char c:arr){
                t=t+c;
            }

            return t;
        
    }
 static boolean vowel(char a){
    if(a=='a'||a=='e'||a=='i'||a=='u'||a=='A'||a=='E'||a=='I'||a=='o'
    ||a=='O'||a=='U'){
    return true;}
    return false;
 }
}



