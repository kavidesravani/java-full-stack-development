import java.util.*;
class removespecialchar{
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      String text=sc.nextLine();
      String cleaned=text.replaceAll("(?i)https?://\\S+|www\\.\\S+"," ");
      cleaned=cleaned.replaceAll("[^a-zA-Z0-9\\s]"," ");
      cleaned=cleaned.toLowerCase();
      cleaned=cleaned.replaceAll("\\s+"," ").trim();
      String[] words;
      if(cleaned.isEmpty())
      {
        words=new String[0];
      }
      else
      {
        words=cleaned.split(" ");
      }
      int wordcount=words.length;
      int characterCount=cleaned.length();
      LinkedHashMap<String,Integer> frequency= new LinkedHashMap<>();
      for(String word:words)
      {
        frequency.put(
          word,frequency.getOrDefault(word,0)+1
        );
      }
      String mostFrequent="";
      int maxCount=0;
      for(String word:frequency.keySet())
      {
        if(frequency.get(word)>maxCount)
        {
          maxCount=frequency.get(word);
          mostFrequent=word;
        }
      }
      System.out.println("SMART TEXT CLEANER");
      System.out.println("cleaned Text"+cleaned);
      System.out.println("Total words"+wordcount);
      System.out.println("Total Characters"+characterCount);
      System.out.println("Unique Words"+frequency.size());
      if(wordcount>0)
      {
        System.out.println("Most Frequent word"+mostFrequent);
        System.out.println("Frequency"+maxCount);
      }
      else{
        System.out.println("No words availabe for analysis");
      }
    }
}