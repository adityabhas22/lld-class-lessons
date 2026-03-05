public abstract class Stone {
    private final StoneGenerationStrategy generationStrategy;

    protected Stone(StoneGenerationStrategy generationStrategy) {
        this.generationStrategy = generationStrategy;
    }

    public String create() {
        return generationStrategy.generate();
    }
}

// "Generation method" abstraction: any way of generating this stone's output
interface StoneGenerationStrategy {
    String generate();
}

class SimpleTextGenerationStrategy implements StoneGenerationStrategy {
    private final String text;

    SimpleTextGenerationStrategy(String text) {
        this.text = text;
    }

    @Override
    public String generate() {
        return text;
    }
}

class SmallStone extends Stone {
    SmallStone() {
        super(new SimpleTextGenerationStrategy("small stone created"));
    }
}

class MediumStone extends Stone {
    MediumStone() {
        super(new SimpleTextGenerationStrategy("medium stone created"));
    }
}

class LargeStone extends Stone {
    LargeStone() {
        super(new SimpleTextGenerationStrategy("large stone created"));
    }
}

class RandomGenerationStrategy implements StoneGenerationStrategy {
    private final String[] texts;

    RandomGenerationStrategy(String[] texts) {
        this.texts = texts;
    }

    @Override
    public String generate() {
        return texts[new Random().nextInt(texts.length)];
    }
}