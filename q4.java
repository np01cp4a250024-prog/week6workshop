import java.util.Scanner;

/**
 * Write a description of class q4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q4
{public static void main(String[] args){
int[] marks={10,20,30,40,50};
for(int i=0; i<=marks.length-1; i++){
System.out.println("Marks:"+ marks[i]);
}
int sum= marks[0]+marks[1]+ marks[2]+ marks[3]+marks[4];
System.out.println("sum of marks:"+sum);
int avg= sum/ 5;
System.out.println("Average marks"+avg);
int greatest= marks[0];
for(int i=1; i<marks.length;i++)
{
    if(marks[i]> greatest){
    greatest= marks[i];
    }
}
System.out.println("Greatest marks:"+ greatest);

int lowest= marks[0];
for(int i=1; i>marks.length;i--)
{
    if(marks[i]< lowest){
    lowest= marks[i];
    }
}
System.out.println("lowest marks:"+ lowest);

//dynamic

Scanner input=new Scanner(System.in);
System.out.println("ask for input (0-4)");
int idx= input.nextInt();
input.nextLine();
System.out.println("Ask for array length ");
int len= input.nextInt();
int[] arr1=new int [len];
for(int i=0;i<=arr1.length; i++){
    System.out.println("pass the value for index"+i);
arr1[i]= input.nextInt();
}
}
}