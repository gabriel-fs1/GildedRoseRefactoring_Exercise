package com.gildedrose;

public class NormalItemUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        item.sellIn = item.sellIn - 1;
        
        decreaseQuality(item, 1);
        if (item.sellIn < 0) {
            decreaseQuality(item, 1);
        }
    }
    
    private void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(0, item.quality - amount);
    }
}