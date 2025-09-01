import java.util.Stack;
public class Browser{
    public String visited(String url){
        return stack.push(url);
    }
    public String backward(String url){

        return stack.pop(url);
    }
    public String foreward(String url){
        return stack;
    }
    public static void main(String[] args) {
        Browser B= new Browser();
        Stack<String>stack=new Stack<>();
        stack.add("google");
        stack.add("facebook");
        stack.add("Linkedin");
        stack.add("github");
    }
}
