public class QUE7 {
    public void pattern5(int n){
        for(int i=0;i<n;i++){
            for(int j=n;j>i;j--){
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
    }

 public static void main(String[] args){
        QUE7 p1= new QUE7();
        p1.pattern5(5);
    }
}
        