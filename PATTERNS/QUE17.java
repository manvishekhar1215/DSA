public class QUE17 {
        public void pattern5(int n){
    for(int i=1;i<n+1;i++){
            for(int j=n;j>i;j--){
                System.out.print("  ");
            }
             int ch=65;
    
            for(int j=ch;j<65+i;j++){
                System.out.print((char)j + " ");
            }
            
            for(int j=ch+i-2; j>=ch; j--){          
                System.out.print((char)j + " ");
            }
           System.out.println();
}
        }
        public static void main(String[] args){
            QUE17 p1= new QUE17();
            p1.pattern5(5);
        }
    }
