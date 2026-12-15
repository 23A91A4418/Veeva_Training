package JavaTest;
import java.util.Scanner;
import java.util.Stack;
public class BracketChecker{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        Stack<Integer> stack=new Stack<>();
        int depth=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='('||c=='['||c=='{'){
                stack.push(i);
                depth=Math.max(depth,stack.size());
            }else{
                if(stack.empty()){
                    System.out.println("INVALID "+i);
                    return;
                }
                char open=s.charAt(stack.peek());
                if((open=='('&&c==')')||
                        (open=='['&&c==']')||
                        (open=='{'&&c=='}')){
                    stack.pop();
                }else{
                    System.out.println("INVALID "+i);
                    return;
                }
            }
        }
        if(stack.empty()){
            System.out.println("VALID "+depth);
        }else{
            System.out.println("INVALID "+stack.get(0));
        }
    }
}