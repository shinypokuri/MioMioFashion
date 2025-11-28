package Security;

/*
@author
Maisha Rahman Chowdhury
*/

public interface IVisitorSystem {

    void registerVisitor(String name, String email, String reason, String expectedFor);
    void displayAllVisitors();
    void checkOutVisitor(String email);
    void flagVisitor(String email, String reason);
    boolean checkActiveVisitor(String email);
    boolean isValidEmail(String email);
    void cancelFlag(String email);
}
