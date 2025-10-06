package EditorClasses;

import AestheticClasses.Aesthetic;
import ParserClasses.Parser;

public class Editor {

    private Parser parser;
    private Aesthetic aesthetic;
    public static Editor instance = null;

    public Editor(){

    }

    public static void makeEditor(Parser p, Aesthetic a){
        if(instance == null) instance = new Editor();

        instance.setAesthetic(a);
        instance.setParser(p);
    }

    public String getParser(){
        return parser.getName();
    }

    public String getAesthetic(){
        return aesthetic.getFont() + " " + aesthetic.getColor() + " " + aesthetic.getStyle();
    }

    public void setParser(Parser parser) {
        this.parser = parser;
    }

    public void setAesthetic(Aesthetic aesthetic) {
        this.aesthetic = aesthetic;
    }
}
