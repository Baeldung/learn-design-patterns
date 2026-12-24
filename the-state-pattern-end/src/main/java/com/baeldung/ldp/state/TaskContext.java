package com.baeldung.ldp.state;

public class TaskContext {

    private TaskState state = new ToDoState();

    public void start() {
        state.start(this);
    }

    public void hold() {
        state.hold(this);
    }

    public void complete() {
        state.complete(this);
    }

    void setState(TaskState state) {
        this.state = state;
    }

    public TaskState getState() {
        return state;
    }
}
