class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int m=0;
        int p=flowerbed.length;
        for(int i=0;i<p;i++){
         if(flowerbed[i]==0){
            if(i==0 ){
                if((i+1)<p){
                    if(flowerbed[i+1]!=1){
                    flowerbed[i]=1;
                    m++;
                    }
                }else{
                    flowerbed[i]=1;
                    m++;
                }

            }else if(i==(p-1)){
                    if((i-1)>=0){
                        if(flowerbed[i-1]!=1){
                    flowerbed[i]=1;
                    m++;
                    }
                    }else{
                        flowerbed[i]=1;
                        m++;
                    }
            }else{
                if(flowerbed[i+1]!=1 && flowerbed[i-1]!=1){
                    flowerbed[i]=1;
                        m++;
                }}
         }

        }
        if(m>=n){
            return true;
        }else{
            return false;
        }
    }
}