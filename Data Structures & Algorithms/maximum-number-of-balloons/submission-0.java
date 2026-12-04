class Solution {
    public int maxNumberOfBalloons(String text) {
        //balloon
        int[] checkBall = new int[7];
        for (char c : text.toCharArray()) {
            if(c == 'b') checkBall[0]++;
            else if(c == 'a') checkBall[1]++;
            else if(c == 'l') {
                if(checkBall[2] == checkBall[3]) checkBall[2]++;
                else checkBall[3]++;
            }else if(c == 'o'){
                if(checkBall[4] == checkBall[5]) checkBall[4]++;
                else checkBall[5]++;
            }
            else if(c=='n') checkBall[6]++;
        }
        
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < checkBall.length; i++) {
            if(checkBall[i] < min) min = checkBall[i];
        }
        
        return min;
    }
}