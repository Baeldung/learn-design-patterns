package com.baeldung.ldp.state;

public class ToDoState implements TaskState {

    @Override
    public void start(TaskContext task) {
        task.setState(new InProgressState());
    }
}
