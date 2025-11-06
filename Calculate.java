class Triangle
{    
 int base;  
   int height; 
   int show() {      
   return (base * height) / 2; 
    } 
} 
 public class Calculate {    
 public static void main(String[] args) {         Triangle t = new Triangle(); 
        t.base = 10; 
        t.height = 16; 
       int area = t.show(); 
        System.out.println("Area of triangle: " + area);  // Fixed line 
    } 
} 
