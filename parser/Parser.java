package parser;

import expr.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import parselet.InfixBinaryOperatorParselet;
import parselet.InfixConditionalParselet;
import parselet.InfixParselet;
import parselet.PostfixOperatorParselet;
import parselet.PrefixNameParselet;
import parselet.PrefixOperatorParselet;
import parselet.PrefixParselet;
import token.*;

public class Parser {

    private int index = 0;
    private final List<Token> tokens = new ArrayList<>(
        Arrays.asList(
            new Token(TokenType.Bang, "!"),
            new Token(TokenType.Name, "foo"),
            new Token(TokenType.Star, "*"),
            new Token(TokenType.Name, "bar")
        )
    );
    private final Map<TokenType, InfixParselet> infixParselets = Map.ofEntries(
        // foo + foo
        Map.entry(
            TokenType.Plus,
            new InfixBinaryOperatorParselet(Precedence.SUM)
        ),
        // foo - foo
        Map.entry(
            TokenType.Minus,
            new InfixBinaryOperatorParselet(Precedence.SUM)
        ),
        // foo * foo
        Map.entry(
            TokenType.Star,
            new InfixBinaryOperatorParselet(Precedence.PRODUCT)
        ),
        // foo ? true : false
        Map.entry(
            TokenType.QuestionMark,
            new InfixConditionalParselet(Precedence.CONDITIONAL)
        ),
        Map.entry(
            TokenType.Bang,
            new PostfixOperatorParselet(Precedence.POSTFIX)
        ),
        Map.entry(
            TokenType.Eq,
            new InfixBinaryOperatorParselet(Precedence.ASSIGNMENT)
        )
    );
    private final Map<TokenType, PrefixParselet> prefixParselets =
        Map.ofEntries(
            // foo
            Map.entry(TokenType.Name, new PrefixNameParselet()),
            // !foo
            Map.entry(
                TokenType.Bang,
                new PrefixOperatorParselet(Precedence.PREFIX)
            ),
            // +foo
            Map.entry(
                TokenType.Plus,
                new PrefixOperatorParselet(Precedence.PREFIX)
            ),
            // -foo
            Map.entry(
                TokenType.Minus,
                new PrefixOperatorParselet(Precedence.PREFIX)
            ),
            // ~foo
            Map.entry(
                TokenType.Tilde,
                new PrefixOperatorParselet(Precedence.PREFIX)
            )
        );

    public Expr parseExpression(int precedence) {
        Token token = consume();
        PrefixParselet prefixParselet = prefixParselets.get(token.tokenType);

        if (prefixParselet == null) {
            throw new ParseException(
                "Unknown token: " + token.toString() + ". Could not parse."
            );
        }

        Expr lhs = prefixParselet.parse(this, token);

        while (precedence < getPrecedence()) {
            token = consume();
            InfixParselet infixParselet = infixParselets.get(token.tokenType);
            lhs = infixParselet.parse(this, lhs, token);
        }

        return lhs;
    }

    public int getPrecedence() {
        InfixParselet parser = infixParselets.get(lookahead(0).tokenType);

        if (parser != null) {
            return parser.getPrecedence();
        }

        return 0;
    }

    public void match(TokenType tokenType) {
        if (current().tokenType == tokenType) {
            consume();
        } else {
            throw new ParseException(
                "Expected: " + tokenType + " found: " + current().toString()
            );
        }
    }

    public Token lookahead(int n) {
        if ((this.index + n) >= this.tokens.size()) {
            return new Token(TokenType.EoF, "<eof>");
        }
        return this.tokens.get(this.index + n);
    }

    public Token consume() {
        Token curr = current();
        this.index++;
        return curr;
    }

    public Token current() {
        if (is_eof()) {
            return new Token(TokenType.EoF, "<eof>");
        }
        return this.tokens.get(index);
    }

    public boolean is_eof() {
        if (index >= this.tokens.size()) {
            return true;
        }

        return false;
    }
}
