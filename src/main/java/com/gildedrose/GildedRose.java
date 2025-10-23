package com.gildedrose;

class GildedRose {
    Item[] items;
    private final ItemUpdaterFactory factory;

    public GildedRose(Item[] items) {
        this.items = items;
        this.factory = new ItemUpdaterFactory(); 
    }

    public void updateQuality() {
        for (Item item : items) {

            ItemUpdater updater = factory.getUpdater(item);
            updater.update(item);
        }
    }
}