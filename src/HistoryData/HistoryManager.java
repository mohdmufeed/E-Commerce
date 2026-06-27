package HistoryData;

import java.util.LinkedList;
import java.util.List;

public class HistoryManager {
    List<History> logs =new LinkedList<>();

    public void addLog(String action){
        logs.add(new History(action));
    }

    public void showLogs(){
        for(History h:logs){
            System.out.println(h);
        }
    }
}
