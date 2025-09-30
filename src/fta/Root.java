package fta;

class Root extends IntermediateEvent {
    public Root(String name, Gate gate) {
        super(name, gate);
    }

    @Override
    public String getName() {
        return super.getName() + " [Root]";
    }
}