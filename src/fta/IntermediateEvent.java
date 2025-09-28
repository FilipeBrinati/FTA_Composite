package fta;

class IntermediateEvent extends Event {
    private Gate gate;

    public IntermediateEvent(String name, Gate gate) {
        super(name);
        this.gate = gate;
    }

    public Gate getGate() {
        return gate;
    }

    public void addChild(Event e) {
        gate.addChild(e);
    }

    @Override
    public boolean evaluate() {
        return gate.evaluate();
    }
}