public class QUE12 {
     public void pattern3(int n) {
   for(int i=1;i<=n;i++){
       for(int j=1; j<=i;j++){
           System.out.print(j);
    }
            for(int j=n;j>i;j--){
                System.out.print(" ");
            }
            for(int j=n;j>i;j--){
                System.out.print("");
            }
           
            for(int j=i; j>=1; j--){
               System.out.print(j);
            }
            System.out.println();
        }
        }
    
    public static void main(String[] agrs){
                QUE12 p1= new QUE12();
                p1.pattern3(5);
        
                    }
}
