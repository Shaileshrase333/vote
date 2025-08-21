package ExceptionHandling16July.vote;

public class UnderageVoterException extends Exception {
    UnderageVoterException(String msg){
        super(msg);
    }

}
