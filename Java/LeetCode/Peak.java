import java.util.List;
import java.util.Stack;

public class Peak {
    public static void main(String[] args) {
        int maxcnt=0;
        int cnt=0;
        List<Integer>st=new Stack<>();
        st.add(3);
        st.add(11);
        st.add(14);
        st.add(16);
        st.add(23);
        st.add(20);
        st.add(16);
        st.add(14);
        st.add(4);
        for(int i=0;i<st.size()-1;i++){
            int num1=st.get(i+1);
            int num2=st.get(i);
            if(num1>num2){
                cnt+=1;
                maxcnt=Math.max(cnt,maxcnt);
            }
        }
        if(maxcnt>1){
            System.out.println("No peak element");
        }
        else{
            System.out.println("There is a peak element");
        }
    

    }
}
