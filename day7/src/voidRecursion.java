public class voidRecursion {
    static int count=0;
    static void recursion(int n){
        if(n>0){

            System.out.println(n);
            recursion(n-1);
        }

    }

    static void Revrecursion(int n){
        if(n==0){
            return;
        }
        else {
            System.out.println(n);
            Revrecursion(n - 1);
        }

    }

    static void Drecursion(int n){
        if(n>0){
            System.out.println(n);
            recursion(n-1);
        }

    }

    static int DRevrecursion(int n){
        if(n<0){
            return 0;
        }
        System.out.println(n);
        return DRevrecursion(n-1);

    }
    public static void main(String[] args){
        DRevrecursion(10);
    }
}
