import java.awt.*;
class First extends Frame{
    First(){
        Button b=new Button("Button");
        b.setBounds(50,50,50,50);
        add(b);
        setSize(500,300);
        setTitle("This is AWT example");
        setLayout(new FlowLayout());
        setVisible(true);
    }
    public static void main(String[] args){
        First f=new First();
    }
}
