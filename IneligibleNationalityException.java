package ExceptionHandling16July.vote;

public class IneligibleNationalityException extends Exception{
    IneligibleNationalityException(String msg){
        super(msg);
    }
}
