public class AreaR { 
     int length;  
   int breadth; 
    public int area() {      
   return length * breadth; 
    } 
 
    public static void main(String[] args) {         AreaR obj = new AreaR();         obj.length = 10;         obj.breadth = 12; 
  int area = obj.area(); 
        System.out.println("The area of the rectangle is: " + area); 
    } 
} 
