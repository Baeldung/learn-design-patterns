package com.baeldung.ldp.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class StatePatternUnitTest {

    @Test
    void givenNewTask_whenMovedThroughLifecycle_thenEachCallChangesState() {
        TaskContext task = new TaskContext();

        task.start();
        assertInstanceOf(InProgressState.class, task.getState());

        task.hold();
        assertInstanceOf(OnHoldState.class, task.getState());

        task.start();
        assertInstanceOf(InProgressState.class, task.getState());

        task.complete();
        assertInstanceOf(DoneState.class, task.getState());
    }

    @Test
    void givenCompletedTask_whenStart_thenIllegalStateException() {
        TaskContext task = new TaskContext();
        task.start();
        task.complete();

        assertThrows(IllegalStateException.class, task::start);
    }

    @Test
    void givenNewTask_whenComplete_thenIllegalStateException() {
        TaskContext task = new TaskContext();

        assertThrows(IllegalStateException.class, task::complete);
    }

    @Test
    void givenNewTask_whenHold_thenIllegalStateException() {
        TaskContext task = new TaskContext();

        assertThrows(IllegalStateException.class, task::hold);
    }

    @Test
    void givenTaskInProgress_whenStart_thenIllegalStateException() {
        TaskContext task = new TaskContext();
        task.start();

        assertThrows(IllegalStateException.class, task::start);
    }

    @Test
    void givenTaskOnHold_whenComplete_thenIllegalStateException() {
        TaskContext task = new TaskContext();
        task.start();
        task.hold();

        assertThrows(IllegalStateException.class, task::complete);
    }

    @Test
    void givenCompletedTask_whenHold_thenMessageNamesOperationAndState() {
        TaskContext task = new TaskContext();
        task.start();
        task.complete();

        IllegalStateException exception = assertThrows(IllegalStateException.class, task::hold);

        assertEquals("Cannot hold a task in DoneState", exception.getMessage());
    }
}
