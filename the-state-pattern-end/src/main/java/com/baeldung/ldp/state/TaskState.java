package com.baeldung.ldp.state;

public interface TaskState {

    default void start(TaskContext task) {
        throw new IllegalStateException("Cannot start a task in " + getClass().getSimpleName());
    }

    default void hold(TaskContext task) {
        throw new IllegalStateException("Cannot hold a task in " + getClass().getSimpleName());
    }

    default void complete(TaskContext task) {
        throw new IllegalStateException("Cannot complete a task in " + getClass().getSimpleName());
    }
}
