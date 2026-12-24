package com.baeldung.ldp.state;

public class Task {

    private TaskStatus status = TaskStatus.TO_DO;

    public void start() {
        switch (status) {
            case TO_DO, ON_HOLD -> status = TaskStatus.IN_PROGRESS;
            case IN_PROGRESS, DONE -> throw new IllegalStateException("Cannot start: " + status);
        }
    }

    public void hold() {
        switch (status) {
            case IN_PROGRESS -> status = TaskStatus.ON_HOLD;
            case TO_DO, ON_HOLD, DONE -> throw new IllegalStateException("Cannot hold: " + status);
        }
    }

    public void complete() {
        switch (status) {
            case IN_PROGRESS -> status = TaskStatus.DONE;
            case TO_DO, ON_HOLD, DONE -> throw new IllegalStateException("Cannot complete: " + status);
        }
    }
}
