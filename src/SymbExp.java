
public class SymbExp {
    private final String str;

    // constructors
    public SymbExp(String str) {
        this.str = str;
    }

    // print
    public void show() {
        System.out.println(str);
    }

    public SymbExp join(String op, SymbExp B) {
        SymbExp A = this;
        SymbExp C = new SymbExp(A.str + " " + op + " " + B.str);
        return C;
    }

    public SymbExp brac(String op) {
        SymbExp A = this;
        SymbExp C = new SymbExp(op + "(" + A.str + ")");
        return C;
    }

    public SymbExp plus(SymbExp B)  {return this.join("+", B);}
    public SymbExp minus(SymbExp B) {return this.join("-", B);}
    public SymbExp times(SymbExp B) {return this.join("*", B);}
    public SymbExp div(SymbExp B) {return this.join("/", B);}
    public SymbExp exp(SymbExp B) {return this.join("^", B);}

    // for division, encap numerator and denominator in brackets
    public SymbExp divBrac(SymbExp B) {
        SymbExp A = this;
        SymbExp C = A.brac("").join("/", B.brac(""));
        return C;
    }

    public SymbExp timesBrac(SymbExp B) {
        SymbExp A = this;
        SymbExp C = A.brac("").join("*", B.brac(""));
        return C;
    }

    public SymbExp expBrac(SymbExp B) {
        SymbExp A = this;
        SymbExp C = A.brac("").join("^", B.brac(""));
        return C;
    }

    public String getString() {
        return this.str;
    }

    public SymbExp withsol(String solTag, String solnum) {
        // withsol('sol2',ewfd.normE,setind(lambda,2))
        SymbExp A = this;
        SymbExp C = new SymbExp("withsol('" + solTag + "', " + A.str + ", setind(lambda," + solnum + "))");
        return C;
    }


    public static void main(String[] args) {
        // test
        String str = "1 + 1";
        SymbExp two = new SymbExp(str);
        two.show();

        SymbExp one = new SymbExp("1");
        SymbExp three = two.join("+", one);
        three.show();

        SymbExp four = three.plus(one);
        four.show();

        SymbExp fourMinusOne = four.minus(one);
        fourMinusOne.show();

        SymbExp fourTimesOne = four.timesBrac(one);
        fourTimesOne.show();

        SymbExp fourInBrac = four.brac("");
        fourInBrac.show();

        SymbExp fourInFn = four.brac("Fn");
        fourInFn.show();

        SymbExp fourDivOne = four.divBrac(one);
        fourDivOne.show();

        SymbExp chain1 = one.plus(one).brac("");
        chain1.show();

        SymbExp withsol1 = four.withsol("sol2", "2");
        withsol1.show();

        SymbExp withsol2 = new SymbExp("6*7").withsol("sol2", "2");
        withsol2.show();

        SymbExp fourExptwo = four.exp(two);
        fourExptwo.show();

        SymbExp fourExptwoBrac = four.expBrac(two);
        fourExptwoBrac.show();

    }
}
