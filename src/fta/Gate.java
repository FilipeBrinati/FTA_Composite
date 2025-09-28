package fta;

import java.util.ArrayList;
import java.util.List;

abstract class Gate {
    protected String name;
    protected List<Event> children = new ArrayList<>();

    public Gate(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addChild(Event e) {
        children.add(e);
    }

    public List<Event> getChildren() {
        return children;
    }

    public abstract boolean evaluate();
}