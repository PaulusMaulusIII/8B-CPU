import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Tokenizer {
    public static List<Pair<Token, Integer>> tokenize(File inFile) throws FileNotFoundException {
        LinkedList<Pair<Token, Integer>> tokens = new LinkedList<>();
        Scanner sc = new Scanner(inFile);

        while (sc.hasNextLine()) {
            String curr = sc.nextLine();
            curr = curr.trim()
                    .replace(",", "")
                    .replace("%a", "%r0")
                    .replace("%b", "%r1")
                    .replace("%c", "%r2")
                    .replace("%d", "%r3")
                    .replace("%rram", "%r5")
                    .replace("%prnt", "%r5")
                    .replace("%sp", "%r6")
                    .replace("%stk", "%r7")
                    .toUpperCase();
            if (curr.startsWith("#") || curr.startsWith(";") || curr.equals(""))
                continue;
            String[] args = curr.split(" ");
            for (String arg : args) {
                boolean token_found = false;
                for (Token token : Token.values()) {
                    if (token.val.equals(arg)) {
                        tokens.add(new Pair<Token, Integer>(token, 0));
                        token_found = true;
                    }
                }
                if (!token_found) {
                    if (arg.startsWith(Token.ADDR.val))
                        tokens.add(new Pair<Token, Integer>(Token.ADDR,
                                Integer.parseInt(arg.replace(Token.ADDR.val, ""))));
                    else if (arg.startsWith(Token.REG.val))
                        tokens.add(
                                new Pair<Token, Integer>(Token.REG, Integer.parseInt(arg.replace(Token.REG.val, ""))));
                    else if (!arg.equals(""))
                        tokens.add(new Pair<Token, Integer>(Token.NUM, Integer.parseInt(arg)));
                }
            }
        }

        sc.close();
        return tokens;
    }
}
