// Example 4: Decimal to Binary Conversion using toBinaryString()
// We can also use the toBinaryString() method of the Integer class to convert a decimal number into binary.

class Main_28 {
  public static void main(String[] args) {
    // decimal number 
    int decimal = 91;
    // convert decimal to binary
    String binary = Integer.toBinaryString(decimal);
    System.out.println(decimal + " in decimal = " + binary + " in binary.");
  }
}
