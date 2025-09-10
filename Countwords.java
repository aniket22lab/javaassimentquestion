public class Countwords{
     public static void main(String[] args) {
         String x = "this is without system class";
         int count=0;
         for(int i=0;i<x.length();i++)
         {
          if(x.charAt(i)==' ' && x.charAt(i+1)!=' ') 
          {
            count++; 
          } 
          
         }
         System.out.println((count+1));
     }
}
