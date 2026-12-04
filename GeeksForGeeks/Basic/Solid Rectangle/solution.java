class Solution {
    public void printSolidRectangle(int n, int m) {
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                System.out.print("*"+ " ");
            }
            System.out.println();
        }
    }
}