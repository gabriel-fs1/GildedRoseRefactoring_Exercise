package com.gildedrose;

public class ItemUpdaterFactory {
    
    private static final String ITEM_AGED_BRIE = "Aged Brie";
    private static final String ITEM_BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String ITEM_SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String ITEM_CONJURED_PREFIX = "Conjured";

    private static final ItemUpdater AGED_BRIE_UPDATER = new AgedBrieUpdater();
    private static final ItemUpdater BACKSTAGE_PASS_UPDATER = new BackstagePassUpdater();
    private static final ItemUpdater SULFURAS_UPDATER = new SulfurasUpdater();
    private static final ItemUpdater CONJURED_UPDATER = new ConjuredUpdater();
    private static final ItemUpdater NORMAL_ITEM_UPDATER = new NormalItemUpdater();

    public ItemUpdater getUpdater(Item item) {
        if (item.name.equals(ITEM_AGED_BRIE)) {
            return AGED_BRIE_UPDATER;
        }
        if (item.name.equals(ITEM_BACKSTAGE_PASS)) {
            return BACKSTAGE_PASS_UPDATER;
        }
        if (item.name.equals(ITEM_SULFURAS)) {
            return SULFURAS_UPDATER;
        }
        if (item.name.startsWith(ITEM_CONJURED_PREFIX)) {
            return CONJURED_UPDATER;
        }

        return NORMAL_ITEM_UPDATER;
    }
}