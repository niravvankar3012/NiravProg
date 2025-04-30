package Arrays;

public class UniqNumber {
    public static void main(String[] args) {
        int[] array ={3,5,4,7,8,4,5};{
            for (int j = 0; j < array.length; j++) {
                if(array[j]==-1) {
                    continue;
                }
                int d=array[j];
                int count=0;
                for (int i = 0; i < array.length; i++) {
                    if (array[i]==d) {
                        array[i]=-1;
                        count++;
                    }
                }
                if(count>1) {
                    System.out.println(" "+d);
                }
            }
        }
    }
}