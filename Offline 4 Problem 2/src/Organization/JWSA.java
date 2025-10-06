package Organization;

import Mediator.Mediator;

public class JWSA implements Organization {

    private String name;
    private Mediator mediator;
    private String indicator;


    public JWSA(String name, String indicator, Mediator mediator){

        this.name = name;
        this.mediator = mediator;
        this.indicator = indicator;
    }



    @Override
    public void requestService(String request) {

        mediator.processRequest(this, request);
    }

    @Override
    public void serve() {

        boolean hasServed = mediator.serveRequest(this);
    }

    @Override
    public void processService() {

    }

    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    @Override
    public String getIndicator() {
        return indicator;
    }

    @Override
    public String getName() {
        return name;
    }
}
