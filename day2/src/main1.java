import java.util.Arrays;
import java.util.OptionalDouble;

public class main1 {
    public static void main(String[] agrs){
        //int [] a={10,20,30,40};
        //Arrays.sort(a);
        //System.out.println(Arrays.toString(a));

        //int [] a={4,3,8,6,1};
        //Arrays.sort(a,1,5);
        //System.out.println(Arrays.toString(a));

        //int [] a={4,3,8,6,1};
        //int index=Arrays.binarySearch(a,1);
        //System.out.println(index);

        //int [] a=new int[5];
        //Arrays.fill(a,10);
        //System.out.println(Arrays.toString(a));

        //int [] a=new int[5];
        //Arrays.fill(a,0,3,10);
        //System.out.println(Arrays.toString(a));

        //int [] a=new int[10];
        //Arrays.setAll(a,i -> (i+1)*10);
        //System.out.println(Arrays.toString(a));

        /*int [] a={10,20,30,40};
        int [] b=Arrays.copyOf(a,5);
        int [] c=Arrays.copyOfRange(a,1,3);
        System.out.println(Arrays.toString(c));*/

        /*int [] a={10,20,30,40};
        int [] b= {0,0,0,0};
        System.arraycopy(a,1,b,0,2);
        System.out.println(Arrays.toString(b));*/

        /*
        int [] a={10,20,30,40};
        int [] b= {10,20,30,40};
        System.out.println(Arrays.equals(a,b));
         */
        /*int[] a={10,20,30,40};
        int sum=Arrays.stream(a).sum();
        System.out.println(sum);*/

        //int[] a={10,20,30,40};
        //System.out.println(Arrays.stream(a).min().orElse(0));

        //int[] a={10,20,30,40};
        //System.out.println(Arrays.stream(a).max().orElse(0));

        //int[] a={10,20,30,40};
        //OptionalDouble avg=Arrays.stream(a).average();
        //System.out.println(avg);


        //int[] a={10,20,30,40};
        //int [] even=Arrays.stream(a).filter(x -> x%2==0).toArray();
        //System.out.println(Arrays.toString(even));

        //int[] a={10,20,30,40};
        //int even=(int) Arrays.stream(a).filter(x -> x%2==0).count();
        //System.out.println(even);

        //int[] a={10,20,30,40};
        //int even=(int) Arrays.stream(a).filter(x -> x%2!=0).count();
        //System.out.println(even);

        //int[] a={8,3,5,3,9,3};
        //int count=(int)Arrays.stream(a).filter(x -> x==3).count();
        //int count=0;
        //for(int number:a){
        //    if(number==3){
        //        count++;
        //    }
        //}
        //System.out.print(count);

        /*int[] a={10,20,30,40,50};
        int left=0;
        int right=a.length-1;
        while(left<right){
            int temp=a[left];
            a[left]=a[right];
            a[right]=temp;
            left++;
            right--;
        }
        System.out.println(Arrays.toString(a));*/

        /*char[] s="hello".toCharArray();
        int left=0;
        int right=s.length-1;
        while(left<right){
            char temp=s[left];
            s[left++]=s[right];
            s[right--]=temp;
        }
        System.out.println(new String(s));*/


        /*String str="mom";
        char[] s=str.toCharArray();
        int left=0;
        int right=s.length-1;
        while(left<right){
            char temp=s[left];
            s[left++]=s[right];
            s[right--]=temp;
        }
        System.out.println((str.equals(new String(s))?"True":"False"));*/

        int[] arr={1,1,2,2,3,4};
        int right=0;
        for(int left=0;left<arr.length;left++){
            if(right==0 || arr[left]!=arr[right-1]){
                arr[right]=arr[left];
                right++;
            }
        }
        System.out.println("k= "+right);
        System.out.println(Arrays.toString(Arrays.copyOf(arr,right)));




    }

}
