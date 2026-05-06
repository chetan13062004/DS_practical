import UpperModule.*;

class UpperImpl extends UpperPOA {

    public String to_upper(String str) {
        return str.toUpperCase();
    }
}