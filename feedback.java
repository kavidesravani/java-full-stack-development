import java.util.*;
public class feedback
{
  public static void main(String args[])
  {
    int positive_count=0;
    int negative_count=0;
    Scanner sc=new Scanner(System.in);
    String feedback=sc.nextLine().toLowerCase();
    String[] pwords={"good","better","satisfied","happy"};
    String[] nwords={"bad","unsatisfactory","can get better","unacceptable","just okay"};
    for(String p:pwords)
    {
      if(feedback.contains(p))
      {
        positive_count++;
      }
    }
    for(String n:nwords)
    {
      if(feedback.contains(n))
      {
        negative_count++;
      }
    }
    System.out.println("Negative word count:"+negative_count);
    System.out.println("Positive word count:"+positive_count);
    if(negative_count >=positive_count)
    {
      System.out.println("Negative feedback is given :( ");
    }
    else
    {
      System.out.println("Positive feedback is given :) ");
    }
  }
}