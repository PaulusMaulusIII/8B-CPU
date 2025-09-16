public enum Token {
    MOV("MOV"       , ""),
    ADD("ADD"       , "10000101"),
    SUB("SUB"       , "10000110"),
    MUL("MUL"       , "10000111"),
    DIV("DIV"       , "10001000"),
    JMP("JMP"       , "11000111"),
    JMPZ("JMPZ"     , "11000001"),
    JMPNZ("JMPNZ"   , "11000010"),
    PUSH("PUSH"     , ""),
    POP("POP"       , ""),
    INC("INC"       , "10001100"),
    DEC("DEC"       , "10001101"),
    ADDR("$"        , ""),
    REG("%R"         , ""),
    NUM(""          , "");

    public final String val;
    public final String bin;

    private Token(String val, String bin) {
        this.val = val;
        this.bin = bin;
    }
}
