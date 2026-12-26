package TP_Composite;

public class RegexValidator implements Processor {

    private String regex;

    public RegexValidator(String regex) {
        this.regex = regex;
    }

    @Override
    public String process(String input) {

        if (!input.matches(regex)) {
            throw new IllegalArgumentException("Format email invalide !");
        }

        return input;
    }
}
