package net.axosotle.food_api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Predicate;

public final class FoodApi {
    public static final String MODID = "food_api";

    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    public static boolean OB_LOADED;
    public static boolean AS_LOADED;


    private FoodApi() {
    }

    public static void init(Predicate<String> isLoaded) {
        OB_LOADED = isLoaded.test("overflowingbars");
        AS_LOADED = isLoaded.test("appleskin");
    }
}
