package Organization;

import Mediator.Mediator;

public interface Organization {

    void requestService(String request);
    void processService();
    void serve();
    void setMediator(Mediator m);
    String getName();
    String getIndicator();

}
