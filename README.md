# Pratt parsing

```text
Expr:
  NameExpr
| PrefixExpr
| OperatorExpr

NameExpr:
  IDENT
  
PrefixExpr:
  ('+' | '-' | '~' | '!') Expr

OperatorExpr:
  Expr ('+' | '-' | '*') Expr
```
