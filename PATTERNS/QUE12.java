public class QUE12 {
    public void pattern12(int n) {
       for(int i=0;i<=n;i++){
           for(int j=1; j<=i;j++){
               System.out.print(j);
           }
           System.out.println();

        
        for(int j=0;j<i;j++){
         System.out.print(" ");

    }
         for(int j=n-1;j>i;j--){
         System.out.print("#");
        }
           for(int j=n;j>i;j--){
         System.out.print("#");
           }
          
        }
         
    }
    
        public static void main(String[] args){
            QUE12 p1= new QUE12();
             p1.pattern12(5);
                  }
    
                }
