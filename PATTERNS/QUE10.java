public class QUE10 {
    public void pattern10(int n) {
    for(int i=1;i<=n;i++){
           for(int j=1; j<=i;j++){
               System.out.print("*");
                   
    }
           System.out.println();
}
    
            for(int i=0;i<n;i++){
            for(int j=n-1;j>i;j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
public static void main(String[] args){
            QUE10 p1= new QUE10();
             p1.pattern10(5);
  
    }
}
