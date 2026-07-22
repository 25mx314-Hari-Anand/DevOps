public class Optimal{

    
    public static isEven(int number){
        boolean[] solution = {true, false};

        return solution[number%2];
    }


    public static void main(String[] args){
        System.out.println(isEven(7));
        System.out.println(isEven(8));
    }

}