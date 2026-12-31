package operators;

public class Assignment {
    public static void main(String [] args){
        int life=30;
        int days=60;
        
        System.out.println(life+=days);
        System.out.println(life-=days);
        System.out.println(life*=days);
        System.out.println(life/=days);
        System.out.println(life==days);
        System.out.println(life%=days);
        System.out.println(life=days);
        

    }
    
}
