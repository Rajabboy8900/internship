import java.util.*;
public class A254{
    public static void main(String[]a){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt(),c[]=new int[n];
        for(int i=0;i<n;i++)c[i]=s.nextInt();
        int m=s.nextInt(),p[]=new int[201];
        while(m-->0)p[s.nextInt()]=s.nextInt();
        for(int x:c)System.out.print((p[x]==0?x:p[x])+" ");
    }
}
