import java.awt.*;
public class Class2{
    Class2(){
        Frame fr = new Frame();
        Label lb = new Label("User Id: ");
        fr.add(lb);
        TextField t = new TextField();
        fr.add(t);
        fr.setSize(500,300);
        fr.setLayout(new FlowLayout());
        fr.setVisible(true);
    }
    public static void main(String[] args){
        Class2 c = new Class2();
    }
}
