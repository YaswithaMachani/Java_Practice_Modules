public class Examptionhandling {
    public static void main(String[] args) {
        int n1=5;
        int n2=0;
        try{
            int res=(int)n1/n2;
            System.out.println(res);
        }
        catch(ArithmeticException e){
            System.out.println(e);
        }
        finally{
            System.out.println("finnally block executed");
        }
    }
}
