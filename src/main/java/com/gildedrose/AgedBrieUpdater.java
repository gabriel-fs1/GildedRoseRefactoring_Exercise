package com.gildedrose;

public class AgedBrieUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        item.sellIn = item.sellIn - 1;
        
        increaseQuality(item, 1);
        if (item.sellIn < 0) {
            increaseQuality(item, 1);
        }
    }
    
    private void increaseQuality(Item item, int amount) {
        item.quality = Math.min(50, item.quality + amount);
    }
}