package utils;

import java.util.UUID;

public class RandomUtils {

    public static String getRandomName() {
        return "User_" + UUID.randomUUID().toString().substring(0, 5);
    }

    public static String getRandomJob() {
        return "QA_" + UUID.randomUUID().toString().substring(0, 3);
    }
}
