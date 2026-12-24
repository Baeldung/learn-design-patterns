package com.baeldung.ldp.state;

public class InProgressState implements TaskState {

    @Override
    public void hold(TaskContext task) {
        task.setState(new OnHoldState());
    }

    @Override
    public void complete(TaskContext task) {
        task.setState(new DoneState());
    }
}
