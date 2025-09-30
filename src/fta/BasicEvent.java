package fta;

class BasicEvent implements Event {
    private String name;
    private boolean occurred;

    public BasicEvent(String name, boolean occurred) {
        this.name = name;
        this.occurred = occurred;
    }

    public void setOccurred(boolean occurred) {
        this.occurred = occurred;
    }

    public boolean isOccurred() {
        return occurred;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean evaluate() {
        return occurred;
    }
}