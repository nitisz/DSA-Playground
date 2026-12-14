/*

1. Array
   - ek data structure hai jo ek hi data type ki multiple values ko ek single variable ke andar store karta hai.


2. Why do we need array ? -> Code1


3. Syntax of Array

        datatype[] variable_name = new datatype[size];

        reference variable
                |
        int[]  arr  =  new  int[5];
          |                |
       datatype            |
                        creating the object in heap memory -> Runtime
                                                              (Dynamic memory allocation) - Assigning memory during execution time.

4. How does array works? -> Code1


5. Continuity of an array
    C/C++ jaise languages mein:
        - Array ke elements memory mein contiguous (continuous) locations par store hote hain.
        - Matlab ek element ke turant baad doosra element memory mein hota hai.
        - Beech mein koi gap nahi hota.
    Java mein:
        - Array ek object hota hai aur Heap Memory mein create hota hai.
        - Java mein array ke elements bhi contiguous memory layout mein store hote hain.
        - Lekin Java guarantee nahi deta ki poora array object Heap mein doosre objects ke saath physically contiguous location par hoga.



6. Index of an array


        int[] arr = { 34,   88,   54,   90,   43}
                      |     |     |     |     |
                      0     1     2     3     4   --> index























 */
