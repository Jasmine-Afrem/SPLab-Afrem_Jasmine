package ro.uvt.info.designpatternslab;

public class AlignRight implements AlignStrategy {
    @Override
    public void render(Paragraph paragraph) {
        System.out.println(">>>> " + paragraph.getText());
    }
}