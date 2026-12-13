package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/** Ties an item with a ribbon (+40). */
public class RibbonDecorator extends ItemDecorator {
    private static final double EXTRA_PRICE = 40;

    public RibbonDecorator(Item item) {
        super(item);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + EXTRA_PRICE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", with a ribbon";
    }
}
