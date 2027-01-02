class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int second=-1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int num=s.charAt(i)-'0';
                if(num>largest){
                    second=largest;
                    largest=num;
                }
                else if(num>second && num!=largest){
                    second=num;
                }
            }
        }
        return second;
    }
}