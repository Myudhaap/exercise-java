import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("=            Exercise 1            =");
        System.out.println("====================================");
        System.out.println("We Always Maker: " + Exercise1.run("We Always Maker"));
        System.out.println("We Always Maker: " + Exercise1.run("Coding is fun"));
        System.out.println("We Always Maker: " + Exercise1.run(""));
        System.out.println("====================================");

        System.out.println();
        System.out.println("====================================");
        System.out.println("=            Exercise 2            =");
        System.out.println("====================================");
        String[] example1 = {"Abc", "bCd"};
        System.out.println(Arrays.toString(example1) + ": " + Exercise2.run(example1));
        String[] example2 = {"Oke", "One"};
        System.out.println(Arrays.toString(example2) + ": " + Exercise2.run(example2));
        String[] example3 = {"Pendanaan", "Terproteksi", "Untuk", "Dampak", "Berarti"};
        System.out.println(Arrays.toString(example3) + ": " + Exercise2.run(example3));
        String[] example4 = {};
        System.out.println(Arrays.toString(example4) + ": " + Exercise2.run(example4));
        System.out.println("====================================");

    }
}
