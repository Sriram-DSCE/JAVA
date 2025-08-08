
public class Main
{
	public static void main(String[] args) 
	{
	    String s="I am bright Student";
	    String word[]=s.split(" ");
	    String king="";
	    String soldier="";
	    for(String words:word){
	    int len=words.length();
	    //System.out.println(len);
	    if(king.length()<len){
	        king=words;
	    }
	    else if(soldier.length()<len && king!=words){
	        soldier=words;
	    }
	    }
	    System.out.println(king);
	    System.out.println(soldier);
	}
}