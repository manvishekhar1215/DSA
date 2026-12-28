public class QUE9 {
    public void pattern5(int n){
        for(int i=0;i<n;i++){
            for(int j=n-1;j>i;j--){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
                System.out.print('*');
            }
            for(int j=0;j<i;j++){
                System.out.print('*');
            }
            System.out.println();
        }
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
    
    public static void main(String[] args){
        QUE9 p1= new QUE9();
        p1.pattern5(5);
    }


}