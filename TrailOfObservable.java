package LibraryManagement;


/*
@Author
Nabilal Aandewadi
Library Management System
*/
public interface TrailOfObservable {

     void addUserObserver(UserObserver userObserver);
     void removeUserObser (UserObserver userObserver);
     void informObservers();


}
