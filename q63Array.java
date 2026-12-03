public class q63Array {
    public static void main(String[] args) {
        /*
An array in Java is a fixed-size container object that stores 
multiple values of the exact same data type in contiguous 
memory locations */
        int[] a=new int[5];//5 index
        a[4]=55;

        //System.out.println(a[4]);
        for (int i=0;i<5;i++){
            System.out.println(a[i]);
        }
        for (int i : a){
            System.out.println(i);
        }
    }
}
/*
0
0
0
0
55
0
0
0
0
55 */