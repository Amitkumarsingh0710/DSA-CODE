import java.util.*; 
public  class ProcessDataPackets{
   public static  void main(String[] args){
       int arr[] = {3,1,4,2,5,1};
       Stack<Integer>  st = new Stack<>();
       int cnt = 0;
       for(int i=0 ;i<arr.length;i++){
           while(!st.empty() && arr[i] >= st.peek()){
                 cnt++;
                 int ele = st.pop();
                 System.out.println("poped out ele is: "+ele);
           }
           st.push(arr[i]);
       }
       System.out.println("The res is : "+ cnt);
   } 
}