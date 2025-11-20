package HwJavaCore;

import java.util.NoSuchElementException;
import java.util.Stack;

public class HwStringBuilder {

    private StringBuilder stringBuilder;
    private Stack<Memento> history;

    public HwStringBuilder(String string){
        this.history = new Stack<>();
        this.stringBuilder = new StringBuilder(string);
    }

    private static class Memento {

        private final String state;

        public Memento(String state) {
            this.state = state;
        }

        public String getState() {
            return state;
        }
    }


    public HwStringBuilder() {
        this.stringBuilder = new StringBuilder();
        this.history = new Stack<>();
    }

    private void saveState(){
        history.push(new Memento(stringBuilder.toString()));
    }

    private void getFromMemento(Memento memento){
        this.stringBuilder = new StringBuilder(memento.getState());
    }

    public HwStringBuilder append(String str){
        saveState();
        stringBuilder.append(str);
        return this;
    }


    public HwStringBuilder delete(int start, int end){
        saveState();
        stringBuilder.delete(start, end);
        return this;
    }

    public HwStringBuilder insert(int offset, String str){
        saveState();
        stringBuilder.insert(offset, str);
        return this;
    }



    public void undo(){
        if (!history.isEmpty()){
            Memento lastState = history.pop();
            getFromMemento(lastState);
        } else {
            System.out.println("Нечего откатывать");
        }
    }

    @Override
    public String toString(){
        return stringBuilder.toString();
    }

}
