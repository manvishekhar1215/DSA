public class QUE8 {
    public void pattern8(int n) {
        for (int i=0;i<=n-1;i++){
        for(int j=0;j<i;j++){
         System.out.print(" ");

    }
         for(int j=n;j>i;j--){
         System.out.print("*");
        }
           for(int j=n-1;j>i;j--){
         System.out.print("*");
           }

          System.out.println();

    }
    
    }
    public static void main(String[] args) {
        QUE8 ob= new QUE8();
            ob.pattern8(5);
        }

}