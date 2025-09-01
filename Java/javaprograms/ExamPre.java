/* 
import java.io.*;
public class ExamPre{
    public static void main(String[] args) {
        File file=new File("output.txt");
        if(file.exists()){
            System.out.println("file exists");
            System.out.println("Writable "+file.canWrite());
            System.out.println("Readable "+file.canRead());
            System.out.println((file.isDirectory()?"Directory":"file"));
            System.out.println("Length "+file.length());
        }
        else{
            System.out.println("File dosen't exist");
        }
    }
}


import javax.swing.*;
public class ExamPre{
    public static void main(String[] args) {
        JFrame f = new JFrame("JCombo box");
        String[] items={"Java","python","C","C++","C#","Ruby"};
        JComboBox <String> comboBox= new JComboBox<>(items);
        f.add(comboBox);
        f.setSize(400,400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new java.awt.FlowLayout());
        f.setVisible(true);
    }
}


import javax.swing.*;
public class ExamPre{
    public static void main(String[] args) {
        JFrame f = new JFrame("JList box");
        String[] items={"Java","python","C","C++","C#","Ruby"};
        JList <String> list= new JList<>(items);
        f.add(list);
        f.setSize(400,400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new java.awt.FlowLayout());
        f.setVisible(true);
    }
}



import javax.swing.*;
public class ExamPre{
    public static void main(String[] args) {
        JFrame f = new JFrame("JList box");
        JCheckBox c1=new JCheckBox("Java");
        JCheckBox c2=new JCheckBox("python");
        JCheckBox c3=new JCheckBox("Dot-net");
        JCheckBox c4=new JCheckBox("Go-Lang");
        f.add(c1);
        System.out.println("\n");
        f.add(c2);
        System.out.println("\n");
        f.add(c3);
        System.out.println("\n");
        f.add(c4);
        f.setSize(400,400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new java.awt.FlowLayout());
        f.setVisible(true);
    }
}


import javax.swing.*;
import javax.swing.event.*;
import java.applet.*;
public class HelloWorld extends Applet implements KeyListener
{
    String msg="";
    int x=20,y=20;
    public void init(){
        addKeyListener(this);
    }
    public void keyPressed(KeyEvent e){
        showStatus("Key Down!");
    }
    public void keyReleased(KeyEvent e){
        showStatus("Key Up!");
    }
    public void keyTyped(KeyEvent e){
        msg+=e.getKeyChar();
        repaint();
    }
    public void paint(Graphics g){
        g.drawString(msg,x,y);
    }
}


import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;

public class ExamPre extends MouseAdapter {
    public ExamPre(){
        JFrame f= new JFrame("Mouse adapter");
        f= new JFrame("Adapter Class Example");
        f.addMouseListener(this); // Add MouseAdapter to the frame
        f.setSize(300, 300);
        f.setLayout(null);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }
    public void MouseClicked(MouseEvent e){
        Graphics g = f.getGraphics();
        g.setColor(Color.BLACK);
        g.fillOval(e.getX(),e.getY(),30,30);
    }
    public static void main(String[]args){
        new ExamPre();
    }
}

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

public class ByteArrayIOExample {
    public static void main(String[] args) {
        String data = "Hello, ByteArray!";
        byte[] input = data.getBytes();

        try (ByteArrayInputStream bis = new ByteArrayInputStream(input);
             ByteArrayOutputStream bos = new ByteArrayOutputStream()) {

            int b;
            while ((b = bis.read()) != -1) {
                bos.write(Character.toUpperCase(b));
            }

            System.out.println("Output: " + bos.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class IOStreamsExample {
    public static void main(String[] args) {
        String data = "Java I/O Streams Example";
        try (FileOutputStream fos = new FileOutputStream("output.txt")) {
            fos.write(data.getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileInputStream fis = new FileInputStream("output.txt")) {
            int content;
            while ((content = fis.read()) != -1) {
                System.out.print((char) content);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Hashtable;

public class DictionaryExample {
    public static void main(String[] args) {
        Dictionary<Integer, String> dict = new Hashtable<>();
        dict.put(1, "One");
        dict.put(2, "Two");
        dict.put(3, "Three");

        Enumeration<Integer> keys = dict.keys();
        while (keys.hasMoreElements()) {
            Integer key = keys.nextElement();
            System.out.println(key + ": " + dict.get(key));
        }
    }
}

import java.io.*;

public class DataOutputStreamExample {
    public static void main(String[] args) {
        String data = "Hello, DataOutputStream!";
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("data.txt"))) {
            dos.writeBytes(data);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileInputStream fis = new FileInputStream("data.txt")) {
            System.out.println("Number of bytes: " + fis.available());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


*/
