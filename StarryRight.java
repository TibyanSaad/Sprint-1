public class StarryRight {

    public static void main(String[] args){
        int row = 5;
        for(int i=row;i>=0;i--){
            for(int j = 1; j<=i; j++){
                System.out.print(" ");
            }
            for (int k = 5; k >= i; k--) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    }



