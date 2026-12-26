package TP_Composite;

public class LowercaseProcessor implements Processor {

    @Override
    public String process(String input) {
        return input.toLowerCase();
    }
}
