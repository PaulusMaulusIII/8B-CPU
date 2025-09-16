import java.util.LinkedList;
import java.util.List;

public class Generator {

    private static Pair<Token, Integer> aReg = new Pair<Token, Integer>(Token.REG, 0);
    private static Pair<Token, Integer> bReg = new Pair<Token, Integer>(Token.REG, 1);
    private static Pair<Token, Integer> cReg = new Pair<Token, Integer>(Token.REG, 2);
    private static Pair<Token, Integer> dReg = new Pair<Token, Integer>(Token.REG, 3);
    private static Pair<Token, Integer> argIn_ramOut = new Pair<Token, Integer>(Token.REG, 4);
    private static Pair<Token, Integer> ramIn_prntOut = new Pair<Token, Integer>(Token.REG, 5);
    private static Pair<Token, Integer> sp = new Pair<Token, Integer>(Token.REG, 6);
    private static Pair<Token, Integer> stk = new Pair<Token, Integer>(Token.REG, 7);

    public static List<String> generateBinary(List<Pair<Token, Integer>> tokens) throws Exception {
        LinkedList<String> binaryInstructions = new LinkedList<>();

        for (int i = 0; i < tokens.size(); i++) {
            Pair<Token, Integer> pair = tokens.get(i);
            Token token = pair.getKey();
            switch (token) {
                case Token.NUM:
                case Token.ADDR:
                    binaryInstructions.add(Encoder.toBin(pair.getValue(), 8));
                    break;
                case Token.MOV:
                    Pair<Token, Integer> source = tokens.get(i + 2);
                    Pair<Token, Integer> destination = tokens.get(i + 1);
                    binaryInstructions.addAll(generateMove(source, destination));
                    i += 2;
                    break;
                case Token.PUSH:
                    Pair<Token, Integer> push_source = tokens.get(i + 1);
                    binaryInstructions.addAll(generateMove(push_source, stk));
                    binaryInstructions.addAll(generateMove(sp, aReg));
                    binaryInstructions.add(Token.INC.bin);
                    binaryInstructions.addAll(generateMove(aReg, sp));
                    i++;
                    break;
                case Token.POP:
                    Pair<Token, Integer> pop_destination = tokens.get(i + 1);
                    binaryInstructions.addAll(generateMove(sp, aReg));
                    binaryInstructions.add(Token.DEC.bin);
                    binaryInstructions.addAll(generateMove(aReg, sp));
                    binaryInstructions.addAll(generateMove(stk, pop_destination));
                    i++;
                    break;
                case Token.ADD:
                case Token.SUB:
                case Token.MUL:
                case Token.DIV:
                    Pair<Token, Integer> arg1 = tokens.get(i + 1);
                    Pair<Token, Integer> arg2 = tokens.get(i + 2);
                    binaryInstructions.addAll(generateMove(arg1, aReg));
                    binaryInstructions.addAll(generateMove(arg2, bReg));
                    binaryInstructions.add(token.bin);
                    i += 2;
                    break;
                case Token.INC:
                case Token.DEC:
                    Pair<Token, Integer> value = tokens.get(i + 1);
                    binaryInstructions.addAll(generateMove(value, aReg));
                    binaryInstructions.add(token.bin);
                    i++;
                    break;
                case Token.JMP:
                case Token.JMPZ:
                case Token.JMPNZ:
                    Pair<Token, Integer> target = tokens.get(i + 1);
                    Pair<Token, Integer> val = tokens.get(i + 2);

                    binaryInstructions.addAll(generateMove(val, bReg));
                    binaryInstructions.addAll(generateMove(target, aReg));
                    binaryInstructions.add(token.bin);

                    i += 2;
                    break;
                default:
                    binaryInstructions.add(token.bin);
                    break;
            }
        }

        return binaryInstructions;
    }

    public static List<String> generateHex(List<Pair<Token, Integer>> tokens) throws Exception {
        return generateHexFromBinary(generateBinary(tokens));
    }

    public static List<String> generateHexFromBinary(List<String> bin) {
        LinkedList<String> hexInstructions = new LinkedList<>();

        for (String binaryInstruction : bin) {
            hexInstructions.add(Encoder.toHex(binaryInstruction, 2));
        }

        return hexInstructions;
    }

    private static List<String> generateMove(Pair<Token, Integer> source, Pair<Token, Integer> destination)
            throws Exception {
        List<String> instructions = new LinkedList<>();
        String instr = "01";
        String addr = "";
        switch (destination.getKey()) {
            case Token.REG:
                switch (source.getKey()) {
                    case Token.ADDR:
                        instr += "101" + Encoder.toBin(destination.getValue(), 3);
                        addr = Encoder.toBin(source.getValue(), 8);
                        break;
                    case Token.NUM:
                        instr += "100" + Encoder.toBin(destination.getValue(), 3);
                        addr = Encoder.toBin(source.getValue(), 8);
                        break;
                    case Token.REG:
                        instr += Encoder.toBin(source.getValue(), 3)
                                + Encoder.toBin(destination.getValue(), 3);
                        addr = "00000000";
                        break;

                    default:
                        break;
                }
                instructions.addAll(List.of(instr, addr));
                break;

            case Token.ADDR:
                switch (source.getKey()) {
                    case Token.ADDR:
                    case Token.NUM:
                        instructions.addAll(generateMove(source, dReg));
                        instructions.addAll(generateMove(dReg, destination));
                        break;
                    case Token.REG:
                        instr += Encoder.toBin(source.getValue(), 3)
                                + "100";
                        addr = Encoder.toBin(destination.getValue(), 8);
                        instructions.addAll(List.of(instr, addr));
                        break;

                    default:
                        break;
                }
                break;

            default:
                throw new Exception("Illegal MOV: Constants can't be destinations!");
        }

        return instructions;
    }
}
