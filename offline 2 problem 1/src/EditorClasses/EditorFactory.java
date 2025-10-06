package EditorClasses;

import AestheticClasses.Aesthetic;
import AestheticClasses.AestheticFactory;
import ParserClasses.Parser;
import ParserClasses.ParserFactory;

public class EditorFactory {

    public static Editor getEditor(String filename){

        Parser parser = ParserFactory.getParser(filename);
        Aesthetic aesthetic = AestheticFactory.getAesthetic(filename);

        Editor.makeEditor(parser, aesthetic);

        return Editor.instance;
    }



}
