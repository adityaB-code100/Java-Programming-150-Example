class TestPrivateConstructor {

  // create private constructor
  private TestPrivateConstructor () {
    System.out.println("This is a private constructor.");
  }

  // create a public static method
  public static void instanceMethod() {

    // create an instance of TestPrivateConstructor class
    TestPrivateConstructor obj = new TestPrivateConstructor();
  }

}

class PrivateConstructor {

  public static void main(String[] args) {

    // call the instanceMethod()
    TestPrivateConstructor.instanceMethod();
  }
}
