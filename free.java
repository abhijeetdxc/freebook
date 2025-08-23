public class Free {

    public static void main (String args[]){
        System.out.println("Helo Abhijeetfreebook");

        Sudents p1= new Sudents();
        p1.walk(2);
    }
}

 class Sudents {

    int name;
    int age;

    void walk(int steps){
        System.out.println("Freebook walks " + steps );
    }

    
}