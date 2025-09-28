package fta;

class ANDGate extends Gate {
    public ANDGate(String name) { super(name); }

    @Override
    public boolean evaluate() {
        for (Event e : children) {
            if (!e.evaluate()) return false;
        }
        return true;
    }
}