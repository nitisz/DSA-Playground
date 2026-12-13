/*

1. Understanding Recursion by:
    - write a function that print hello world - message program
    - write a function that takes in a number and print it - number program
     print first 5 numbers: 1 2 3 4 5

2. How function call works in language:

   Understood stack memory diagram by taking above number example
        - While the function is not finished executing, it will remain in stack.
        - When a function finished executing, it is removed from stack and the flow of program is restored to where that function is called.


3. Recursion - A function that call itself.

    - Base Condition -> Condition where the recursion stops making new call
                        if no base condition - function call will keep happening, stack will filled again and again
                        --> Memory of computer executed the limit -> Stackoverflow


4. Why Recursion ? Why do we need recursion ?
Ans - It helps us in solving bigger/complex problems in a simple way.
    - You can convert recursion solutions into iteration and vice versa.
    - Space complexity is not constant because of recursive calls.
    - It helps us in breaking down bigger problem into smaller problems.


5. Example - Fibonacci number - 0, 1, 1, 2, 3, 5, 8, 13
             Common sense says: f(n) = f(n-1) + f(n-2) -> This is known as recurrence relation

            * break it down into smaller problem.
            * the base condition is represented by answer we already have -> In this case we know that f(0) = 0, f(1) = 1


6. How to understand & approach a problem ?
    1. Identify if you can break down problem into smaller problem.
    2. Write the recurrence relation.
    3. Draw the recursive tree.
    4. About the tree.
        - see the flow of function, how they are getting in stack.
        - identify and focus on left tree calls and right tree calls.
        - draw the tree and pointers again and again using pen and paper.
        - use a debugger to the flow.
    5. See how the values are returned at each step.
       See where the function call come out. In the end, you will come out of the main function.



7. Binary Search with recursion - pending as i not study about binary search before









 */