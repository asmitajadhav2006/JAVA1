package Datatypes;

public class datatype {
    public static void main(String [] args){
        //TYPECASTING OF DATA
          //1. IMPLICIT :AUTOMATIC CONVERSION OF SMALL DATATYPE IN THE BIG DATATYPE WITHOUT ERROR OCCURANCE
          //if  it is not in the range specificed then data loss occur over there.
       
           byte num8=124;
           byte newnum=num8;
           System.out.println(num8);
          
          
           //2. EXPLICIT : NEED TO DO MANULA CONVERSION BY CONVERTING BIG DATATYPE INTO SMALL DATATYPE 
           
           long num55=123456789;
           long newnum6=(int)(num55);
           System.out.println("newnum6");


  
      //primitive data types
      // numeric data types short,int,byte,long
       //1. byte    
       byte num1=127;
         System.out.println(num1);

         //2. short
         short num2=32767;  
         System.out.println(num2);

         //3. int   
         System.out.println(2147483647);

        //4. long   
         long num4=9223372036854775807L;
        System.out.println(num4);
         
        //5. float
         float num5=3.4028235E38f;
         System.out.println(num5);

         //6. double
         double num6=1.7976931348623157E308d;
         System.out.println(num6);
    // non-numeric data types
         //7. char
         char ch='A';
         System.out.println(ch);
         
         char ch1='a';
         System.out.println("ch1: " + (ch1+2));

char ch2='1';
System.out.println((char)(ch2+2));

        
         //8. boolean char,float
         boolean isJavaFun=true;
         System.out.println(isJavaFun);

    
}
}
/*It is just a type of data that defines the value stored in memory (Variable) called as Datatype*/


/*SYNTAX:
DATATYPE VARIABLE=VALUE;*/

