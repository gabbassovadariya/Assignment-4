package model;

public interface Maintainable {
    void repair();
    void clean();
    int getCondition();
    String getCareInstructions();
    boolean needsReplacement();
}