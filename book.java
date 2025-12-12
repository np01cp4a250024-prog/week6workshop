
/**
 * Write a description of class book here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class book
{ public static void main(String[] args){
    String[] categories={"Nepali","Fiction"};

    String[][] titles= {{"Asahamati - 5"},{"Pride and Prejudice"}};
    double[][] prices= {{560.0},{790.0}};
    
    for(int i=0; i< categories.length; i++)
     {
        System.out.println("Categories :" +categories[i]);
        System.out.println("Titles :" +titles[i][0]);
        System.out.printf("Prices : %.2f\n", prices[i][0]);
     }
}
}