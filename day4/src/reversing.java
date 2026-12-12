public class reversing {
    public static void main(String [] agrs){
        String a="I am inevitable";
        String b="";
        /*for(int i=a.length()-1;i>=0;i--){
            b+=a.charAt(i);
        }
        System.out.println(b);*/
        char[] s=a.toCharArray();
        int left=0;
        int right=a.length()-1;
        while(left<right){
            char temp=s[left];
            s[left]=s[right];
            s[right]=temp;
            left++;
            right--;
        }
        System.out.println(new String(s));
    }
}
