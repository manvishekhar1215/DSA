public class QUE5 {
    public void pattern5(int n){
        for(int i=0;i<n;i++){
            for(int j=n;j>i;j--){
                System.out.print("*");
            }
            System.out.println();

        }
    }
    
    public static void main(String[] args){
        QUE5 p1= new QUE5();
        p1.pattern5(5);
    }
}
