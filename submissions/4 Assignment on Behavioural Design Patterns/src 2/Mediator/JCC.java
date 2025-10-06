package Mediator;

import Organization.Organization;

import java.util.ArrayList;

public class JCC implements Mediator {

    private ArrayList organizations;
    private ArrayList queue;

    public JCC(){

        organizations = new ArrayList<Organization>();
        queue = new ArrayList< ArrayList<Request> >();
    }

    @Override
    public void processRequest(Organization organization, String request){

        Organization org = null;
        int index = -1;

        for(int i=0; i<organizations.size(); i++){

            Organization temp = (Organization) organizations.get(i);

            if(temp.getIndicator().equals(request) && !request.equals(organization.getIndicator())){
                org = temp;
                index = i;
                break;
            }
        }

        if(org != null) {

            Request request1 = new Request(organization, org);
            System.out.println(organization.getName() + " requests for " + request + " service\n");

            ( (ArrayList) queue.get(index)).add(request1);
        }
        else System.out.println("Invalid request from " + organization.getName() + "\n");
    }

    @Override
    public void notifyParticipant(Request request){

        Organization servedBy = request.getRequestTo();
        Organization servedTo = request.getRequestFrom();

        System.out.println(servedBy.getName() + " serves the request of " + servedTo.getName() + "\n");
        servedTo.processService();
    }

    public boolean serveRequest(Organization org){

        int i = organizations.indexOf(org);
        ArrayList Q = (ArrayList) queue.get(i);

        Request request = null;


        if( Q.size() > 0) request = (Request) Q.get(0);


        if(request == null) {
            System.out.println(org.getName() + " has no pending request\n");
            return false;
        }
        else {
            Q.remove(0);
            notifyParticipant(request);
            return true;
        }
    }

    public void addOrganization(Organization organization){

        organizations.add(organization);
        queue.add(new ArrayList<Request>());
        organization.setMediator(this);
    }

}
