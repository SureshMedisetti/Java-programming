public class Pyramid {
    public static void main(String[] args) {
        int n = 5;
        for(int i=0;i<n;i++){
            for(int j=i;j<n-1;j++){
                System.out.print("  ");
            }
            for(int j=i+1;j<(i+1)*2;j++){
                System.out.print(j + " ");
            }
            for(int j=i-1;j>=0;j--){
                System.out.print((i+j+1)+" ");
            }
            System.out.println();
        }
    }
}
