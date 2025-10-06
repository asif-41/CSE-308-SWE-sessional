package Mediator;

import Organization.Organization;

public class Request {

    private Organization requestFrom;
    private Organization requestTo;

    public Request(Organization requestFrom, Organization requestTo){

        this.requestFrom = requestFrom;
        this.requestTo = requestTo;
    }

    public Organization getRequestFrom() {
        return requestFrom;
    }

    public void setRequestFrom(Organization requestFrom) {
        this.requestFrom = requestFrom;
    }

    public Organization getRequestTo() {
        return requestTo;
    }

    public void setRequestTo(Organization requestTo) {
        this.requestTo = requestTo;
    }
}
