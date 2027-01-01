public class QUE13 {
    public void pattern13(int n) {
          int  count=1;
        for (int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){

         System.out.print(count+" ");
           count=count+1;
        }
          System.out.println();
       }
    }
     public static void main(String[] agrs){
                QUE13 p1= new QUE13();
                p1.pattern13(5);
        
                    }
}