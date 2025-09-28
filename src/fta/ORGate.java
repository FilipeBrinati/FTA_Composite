package fta;

class ORGate extends Gate {
    public ORGate(String name) { super(name); }

    @Override
    public boolean evaluate() {
        for (Event e : children) {
            if (e.evaluate()) return true;
        }
        return false;
    }
}