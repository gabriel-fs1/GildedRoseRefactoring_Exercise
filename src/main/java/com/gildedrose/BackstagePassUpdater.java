package com.gildedrose;

public class BackstagePassUpdater implements ItemUpdater {

    private static final int QUALITY_MAX = 50;
    private static final int QUALITY_MIN = 0;

    @Override
    public void update(Item item) {

        item.sellIn = item.sellIn - 1;

        if (item.sellIn < 0) {
            item.quality = QUALITY_MIN;
            return;
        }

        increaseQuality(item, 1);

        if (item.sellIn < 10) { 
            increaseQuality(item, 1);
        }

        if (item.sellIn < 5) {
            increaseQuality(item, 1);
        }
    }

    private void increaseQuality(Item item, int amount) {
        item.quality = item.quality + amount;
        if (item.quality > QUALITY_MAX) {
            item.quality = QUALITY_MAX;
        }
    }
}