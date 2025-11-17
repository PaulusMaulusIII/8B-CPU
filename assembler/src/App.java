import java.io.File;
import java.io.FileWriter;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        File in = null, bin = null, out = null;

        for (int i = 0; i < args.length; i++) {
            if (args[i] == "-i")
                in = new File(args[i + 1]);
            if (args[i] == "-o")
                out = new File(args[i + 1]);
        }

        if (in == null || out == null) {
            new File("build/").mkdir();
            in = new File("in.asm");
            bin = new File("build/out.bin");
            out = new File("build/out.hex");
        }

        System.out.println();
        System.out.println("Program");
        Scanner fs = new Scanner(in);
        while (fs.hasNextLine()) {
            System.out.println(fs.nextLine());
        }
        fs.close();

        System.out.println();
        System.out.println("Stage 1: Tokenization");
        List<Pair<Token, Integer>> tokens = Tokenizer
                .tokenize(in);
        for (Pair<Token, Integer> pair : tokens) {
            System.out.println(pair.getKey() + " : " + pair.getValue());
        }

        System.out.println();
        System.out.println("Stage 2: Binary Generation");
        List<String> binaryInstructions = Generator.generateBinary(tokens);
        for (String string : binaryInstructions) {
            System.out.println(string);
        }

        FileWriter bw = new FileWriter(bin);
        for (String string : binaryInstructions) {
            bw.write(string + " ");
        }
        bw.close();

        System.out.println();
        System.out.println("Stage 3: Hex Generation");
        List<String> hexInstructions = Generator.generateHex(tokens);
        for (String string : hexInstructions) {
            System.out.println(string);
        }

        FileWriter hw = new FileWriter(out);
        for (String string : hexInstructions) {
            hw.write(string + " ");
        }
        hw.close();
    }
}
