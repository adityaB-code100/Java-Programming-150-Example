// Example 2: Display Fibonacci series using while loop
class Main_5 {
  public static void main(String[] args) {
    int i = 1, n = 10, firstTerm = 0, secondTerm = 1;
    System.out.println("Fibonacci Series till " + n + " terms:");
    while (i <= n) {
      System.out.print(firstTerm + ", ");
      int nextTerm = firstTerm + secondTerm;
      firstTerm = secondTerm;
      secondTerm = nextTerm;
      i++;
    }
  }
}
