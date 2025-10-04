
class InvalidAgeException extends Exception{
    public InvalidAgeException(String message){
        super(message);
    }
    
}
public class CustomException{
    public static void invalidage(int age)throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Age must be above or equal to 18");
        }
        else{
            System.out.println("you are eligible to vote");
        }

    }
    public static void main(String[] args) {
        int age=17;
        try{
            invalidage(age);
        }
        catch(InvalidAgeException e){
            System.out.println("Exception : "+e.getMessage());
        }
    }
}
