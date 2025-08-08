public class remove_duplicate {
    public static void main(String[] args) {
        String s = "success";
        String v=" ";
        for(int i=0;i<s.length();i++) {
            for(int j=0;j<v.length();j++) {
                if(s.charAt(i)!=v.charAt(j)){
                    v= " "+ s.charAt(i);

                }

            }
        }
        System.out.println(v);
    }
}
