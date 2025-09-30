package fta;

class IntermediateEvent implements Event {
    private String name;
    private Gate gate;

    public IntermediateEvent(String name, Gate gate) {
        this.name = name;
        this.gate = gate;
    }

    public Gate getGate() {
        return gate;
    }

    public void addChild(Event e) {
        gate.addChild(e);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean evaluate() {
        return gate.evaluate();
    }
}