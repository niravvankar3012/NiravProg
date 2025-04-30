package Arrays;


public class BooleanisEmpty{
    public static void main(String[] args) {
        int[] arr= new int[5];
        int index = 0;
        index = insert(arr,10,index);
        index = insert(arr, 20, index);
        index = insert(arr, 30, index);
        index = insert(arr, 40, index);
        index = insert(arr, 50, index);
        index = insert(arr, 60, index);


//        index=User.Delete(arr,50,index);


    //    System.out.println(Arrays.toString(arr));

        //  update(arr,30,300,index);
//        Search(arr,60,index);

//        Print(arr,index);
//        Size(index);

        System.out.println(BooleanisEmpty(index));

    }

    private static boolean BooleanisEmpty(int index){
        if (index==0){
            return true;
        }else {
            return false;
        }
    }


    private static void Size(int index) {
        System.out.println("size of array is " + index);
    }

    private static int Delete(int[]arr,int value,int index){
        for (int i=0;i<index;i++){
            if (arr[i]==value){
                for (int j = i; j <index-1; j++) {
                    arr[i]=arr[j+1];
                }
                index--;
            }
        }
        return index;
    }


    private static void Search(int[]arr,int value,int index){
        for (int i = 0; i <index; i++) {
            if (arr[i]==value){
                System.out.println("Present");
                return;
            }
        }
        System.out.println("not Present");
    }



    private static void update(int[] arr,int oldvalue,int newvalue, int index){
        for(int i=0;i<index;i++){
            if(arr[i]==oldvalue){
                arr[i]=newvalue;
            }
        }
    }


    private static void Print(int[] arr,  int index) {
        for (int i = 0; i < index; i++) {
            System.out.print(arr[i] + " ");
        }

    }

    private static int insert(int[] arr, int value, int index) {
        if (index == arr.length) {
            System.out.println("arr is full");
            return index;
        }
        arr[index]=value;
        index++;
        return index;
    }
}



