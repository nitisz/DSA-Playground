public class Code1 {
    public static void main(String[] args) {
        // Q: store a roll number
        int a = 52;

        // Q: store a person's name
        String name = "Nits";

        // Q: store 5 roll numbers
        int rno1 = 1;
        int rno2 = 2;
        int rno3 = 3;
        int rno4 = 4;
        int rno5 = 5;

        // syntax
        // datatype[] variable_name = new datatype[size];

        // store 5 roll numbers:
        int[] rnos = new int[5];

        //or directly
        int[] rnos2 = {1,2, 3, 4, 5};


        int[] ros;  // declaration of array, ros is getting defined in the stack
        ros = new int[5]; // initialization: actually here object is being created in the memory (heap)


    }
}
