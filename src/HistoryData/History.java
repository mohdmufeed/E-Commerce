package HistoryData;

import java.time.LocalDateTime;

public class History {
    private String actions;
    private LocalDateTime time;

    public History(String actions) {
        this.actions = actions;
        this.time = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return time + " " + actions;
    }
}
