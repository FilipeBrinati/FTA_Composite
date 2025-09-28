package fta;

abstract class Event {
    protected String name;

    public Event(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Avalia se este evento ocorre (para leaf retorna occurred; para intermediate delega ao gate)
    public abstract boolean evaluate();
}
