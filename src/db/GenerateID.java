package db;

public class GenerateID {
    private static long productId = 0;
    private static long characterId = 0;

    public static long generateProductId() {
        return ++productId;
    }

    public static long generateCharacterId() {
        return ++characterId;
    }
}
