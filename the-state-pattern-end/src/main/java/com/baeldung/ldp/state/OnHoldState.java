package com.baeldung.ldp.state;

public class OnHoldState implements TaskState {

    @Override
    public void start(TaskContext task) {
        task.setState(new InProgressState());
    }
}
