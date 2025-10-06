import EditorClasses.Editor;
import EditorClasses.EditorFactory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("Enter a filename: ");

        Scanner sc = new Scanner(System.in);

        while(true){
            String filename = sc.nextLine();
            filename = filename.toLowerCase();

            EditorFactory.getEditor(filename);
            System.out.println("Editor: " + Editor.instance.getParser() + " " + Editor.instance.getAesthetic());

        }

    }
}
