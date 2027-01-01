public class QUE16 {
    public void pattern3(int n) {
        int ch=65;
    for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
            System.out.print((char)ch+ " ");
        }
        ch++;
        System.out.println();
}
    }
    public static void main(String[] args){
        QUE16 p1= new QUE16();
        p1.pattern3(5);
      }
    }