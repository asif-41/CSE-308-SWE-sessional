package Server;

import Subject.Subject;
import java.util.ArrayList;

public abstract class Observer {

    protected ArrayList<Subject> subjects;
    public abstract ArrayList<Subject> getSubjects();
    public abstract void sendUpdate(String msg);
}
