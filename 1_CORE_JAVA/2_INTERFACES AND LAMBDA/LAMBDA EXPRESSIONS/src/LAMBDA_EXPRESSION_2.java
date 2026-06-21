/// Anonymous Class in Java

/// An Anonymous Class is a class that has no name and is declared and instantiated at the same time.
/// It is generally used when we need to create an object for one-time use without creating a separate class file.

class A{

    public void Show(){
        System.out.println("in A Show");
    }

    public void disp(){
        System.out.println("in display");
    }
}

class B extends A{

    public void Show(){
        System.out.println("in B Show");
    }
}


public class LAMBDA_EXPRESSION_2 {

    public static void main(String[] args) {

        /// we can also create anonymous inner classes to override the methods instead of inheriting
        /// behind the scenes the compiler creates a class of the body then it creates a object for that
        /// here in the example Body is method Show and the object is A.
        A obj = new A(){
            public void Show(){
                System.out.println("in new Show");
            }

            public void getData(){
                System.out.println("new Data");
            }

            /// now we can't call this directly with the *obj* object because this act as a specilization
            /// method for the A class

        };

//         now calling the function
        obj.Show();

        // now what if we create a new method inside a anonymous class

        new A(){
            public void Show(){
                System.out.println("in new Show");
            }

            /// new method

            public void getData(){
                System.out.println("new Data");
            }
            /// now to acces that method we can do that way
        }.getData();
    }

}
