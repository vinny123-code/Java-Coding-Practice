import java.util.*;
import java.util.stream.*;

public class ValidParentheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();Deque<Character>d=new ArrayDeque<>();boolean ok=true;for(char c:s.toCharArray()){if(c==' ('.charAt(1)||c=='['||c=='{')d.push(c);else if(c==')'||c==']'||c=='}'){if(d.isEmpty()){ok=false;break;}char o=d.pop();if((c==')'&&o!='(')||(c==']'&&o!='[')||(c=='}'&&o!='{'))ok=false;}}System.out.println(ok&&d.isEmpty());
    }
}
