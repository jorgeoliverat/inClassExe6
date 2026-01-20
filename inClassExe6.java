package exercises;
import java.util.Scanner;
//In class exercise 6: CSC222
//author: Jorge Olivera
//date: 15/12/2025


public class inClassExe6 {
	public static void main (String [] args) {
		instruction();
		while(true) {
			int choice = menu();
			if (choice == 3)
			{
				System.out.println("Bye");
				System.exit(0);
			}
			else 
				draw_shape(choice);
		}			
	}


//1. Instruction method
public static void instruction() {
	System.out.println("This programs draws a diamond or a triangle witha size that the user selects using a specific characterthat will be entered at the keyboard.");
}

//2. menu method
public static int menu() {
System.out.println("1) triangle");
System.out.println("2) diamond");
System.out.println("3) quit");
Scanner keyboard = new Scanner (System. in) ;
System.out.print("Enter a choice: ");
int choice = keyboard.nextInt();
//input validation
while(choice!=1 && choice!=2 && choice!=3){
System.out.println("Invalid input!");
System.out.print("Enter another choice:");
choice = keyboard.nextInt();
}
return choice;
}


//3 draw_shape method
public static void draw_shape(int choice){
//ask for the size
int size = get_size();
//ask for the char
char c = get_char ();
//invoke draw_triangle or draw _diamond method based upon choice
if (choice==1)
//invoke draw_triangle
draw_triangle(size, c) ;
if(choice==2)
//invoke draw diamond 
draw_diamond (size, c) ;
}


//4
public static int get_size(){
Scanner keyboard = new Scanner (System. in) ;
System.out.print("Enter the size of the shape: ");
int size = keyboard.nextInt();
return size;
}

//5
public static char get_char(){
Scanner keyboard = new Scanner(System.in);
System.out.print("Enter the char of the shape: ");
char c = keyboard.next().charAt(0);
return c;
}


//6
public static void draw_triangle(int size, char c){
for(int i=0; i<size; i++) 
{
for(int k=0; k<size-i-1;k++)//for padding spaces
System.out.print(" ");
for(int j=0; j<2*i+1; j++)//inner loop decides how many char per row
System.out.print(c);
System.out.println();
}
}

//7
public static void draw_diamond (int size, char c){
draw_triangle(size,c);
draw_bottom(size, c);
}

//8
public static void draw_bottom(int size, char c){
for(int i=0; i<size-1; i++) {
for(int k=0; k<i+1;k++)//for padding spaces
System.out.print(" ");
for (int j=0; j<2*(size-i-1)-1; j++) //inner loop decides how many char per row
System.out.print(c);
System.out.println();
}
}
}