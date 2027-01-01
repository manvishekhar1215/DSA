public class QUE15 {
  public void pattern14(int n) {
        int ch=65;
        for (int i=n;i>=1;i--){
              for(int j=ch;j<ch+i;j++){
                System.out.print((char)j + " ");
}
        System.out.println();

        }
    }
    public static void main(String[] args){
        QUE15 p1= new QUE15();
        p1.pattern14(5);
      }
    }