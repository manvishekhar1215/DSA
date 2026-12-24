public class QUE1 {
    public void pattern1(int n ){
        for (int i=0 ; i<n;i++){
            for (int j =0 ;j<n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
        public static void main(String[] args) {
            QUE1 p1 = new QUE1();
            p1.pattern1(5);
        }
    
}