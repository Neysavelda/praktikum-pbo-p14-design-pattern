package perkuliahan.command;

public interface PerintahKrs {
    boolean execute();
    void undo();
    String getPesan();
}