//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int M[]=new int[]{0,9,1,3,5,6,4};

        for(int i=0;i<M.length;i++){
            int count=0;
            for(int j=0;j<M.length;j++){
                if(M[i]>M[j]){
                    count++;
                }
            }
            int teamp=M[i];
            M[i]=M[count];
            M[count]=teamp;
        }
        for(int i=0;i<M.length;i++){
            System.out.print(M[i]+" ");
        }

    }
}