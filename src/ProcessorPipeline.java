package TP_Composite;

import java.util.ArrayList;
import java.util.List;

public class ProcessorPipeline implements Processor {

    private List<Processor> processors = new ArrayList<>();

    public void addProcessor(Processor processor) {
        processors.add(processor);
    }

    @Override
    public String process(String input) {

        String result = input;

        for (Processor processor : processors) {
            result = processor.process(result);
        }

        return result;
    }
}
