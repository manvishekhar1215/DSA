public class QUE14 {
    public void pattern14(int n) {
        int ch=65;
        for (int i=1;i<=n;i++){
            for(int j=ch;j<65+i;j++){
                System.out.print((char)j + " ");
            }
            System.out.println();
    }
    }
    public static void main(String[] args){
        QUE14 p1= new QUE14();
        p1.pattern14(5);
      }
    }

