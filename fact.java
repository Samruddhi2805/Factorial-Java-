import java.util.* ;
public class fact
{
public static void main(String args[])
{
int i,n,res,f=1;
Scanner scan=new Scanner(System.in);
System.out.println("Enter a digit=");
n=scan.nextInt();

for(i=1;i<=n;i++)
{
f=f*i;
}
System.out.println("Factorial is= " + f);
}
}