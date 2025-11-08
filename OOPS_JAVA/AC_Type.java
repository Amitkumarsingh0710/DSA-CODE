import java.util.*;

public class AC_Type {
    public static ArrayList<String> FilterAcType(HashMap<String, String> map,String type){
         ArrayList<String> arr = new ArrayList<String>();
         for(Map.Entry<String,String> s : map.entrySet())
         {
            String str = s.getValue();
            if(str.equalsIgnoreCase(type))
            {
                arr.add(s.getKey());
            }
        }
        return arr;
    }

    public static int recordCount(HashMap<String, String> map,String type){
         int cnt =0;
         for(Map.Entry<String,String> s : map.entrySet())
         {
            String str1 = s.getValue();
            if(str1.equalsIgnoreCase( type))
            {
                System.out.println(s.getValue());
                cnt++;
            }
         }
         
         return cnt==0?-1:cnt;
    }
    public static void main(String[] args) {
        HashMap<String,String> mp = new HashMap<>();
        System.out.println("Enter the Number of pairs:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            System.out.print("Enter the service code: \t ");
            String srv = sc.next();
            System.out.print("Enter the ac Type:");
            String type = sc.next();
            mp.put(srv,type);
        }

        for(Map.Entry<String,String> s : mp.entrySet())
        {
            System.out.println("Key: "+s.getKey());
            System.out.println("Value: "+s.getValue());
        }
       
        int cntAns = recordCount(mp,"Split");
        System.out.println("Count is : "+cntAns);

        ArrayList<String> ans = FilterAcType(mp,"Split");

        for(int i=0;i<ans.size();i++)
        {
             System.out.println(ans.get(i));
        }
    }
}
