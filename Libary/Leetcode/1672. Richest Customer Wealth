class Solution {
    public int maximumWealth(int[][] accounts) {
        int[] mass = new int [accounts.length];
        int sum=0;
        int min;
        for (int i=0, k=0; i<accounts.length; i++){
            for (int j=0; j<accounts[i].length; j++){
                sum+=accounts[i][j];
            }
            mass[k++]=sum;
            sum=0;
        }
        min=mass[0];
        for (int z=0; z<mass.length; z++){
            if (mass[z]>min){
                min=mass[z];
            }
        }
        return min;
    }
}