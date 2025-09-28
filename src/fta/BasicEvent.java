package fta;

class BasicEvent extends Event {
    private boolean occurred;

    public BasicEvent(String name, boolean occurred) {
        super(name);
        this.occurred = occurred;
    }

    public void setOccurred(boolean occurred) {
        this.occurred = occurred;
    }

    public boolean isOccurred() {
        return occurred;
    }

    @Override
    public boolean evaluate() {
        return occurred;
    }
}
