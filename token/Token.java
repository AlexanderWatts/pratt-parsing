package token;

public class Token {

    public TokenType tokenType;
    public String literal;

    public Token(TokenType tokenType, String literal) {
        this.tokenType = tokenType;
        this.literal = literal;
    }

    @Override
    public String toString() {
        return literal;
    }
}
