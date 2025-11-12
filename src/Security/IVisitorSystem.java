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
}
