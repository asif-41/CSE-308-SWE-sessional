package Mediator;

import Organization.Organization;

public interface Mediator {

    void notifyParticipant(Request request);
    void processRequest(Organization organization, String request);
    boolean serveRequest(Organization org);
    void addOrganization(Organization organization);
}
