package ParserClasses;

public class ParserFactory {

    public static Parser getParser(String filename){

        String[] temp = filename.split("\\.");
        int len = temp.length;

        Parser ret = null;

        if(temp[len-1].equals("c")) ret = new CParser();
        else if(temp[len-1].equals("cpp")) ret = new CPPParser();
        else if(temp[len-1].equals("py")) ret = new PYParser();

        return ret;

    }

}
