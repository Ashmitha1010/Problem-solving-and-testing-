public class AccessArrayElement {
public static void main(String[] args) {
// Declare and initialize the array
int[] numbers = {10, 20, 30, 40, 50};

// Given index
int index = 2;

// Check if the index is valid
if (index >= 0 && index < numbers.length) {
System.out.println("Element at index " + index + " is: " + numbers[index]);
} else {
System.out.println("Invalid index.");
}
}
}
