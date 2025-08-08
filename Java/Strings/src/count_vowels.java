public class count_vowels {
    public static void main(String[] args) {
        String s="program";
        String v="aeiou";
        int count=0;
        for(int i=0;i<s.length();i++) {
            for(int j=0;j<v.length();j++) {
                if(s.charAt(i)==v.charAt(j)){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
