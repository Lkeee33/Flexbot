package com.amazon.rabbit.android.util;

import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Random;

/* JADX INFO: loaded from: classes12.dex */
public final class CollectionUtils {
    private static final Random RANDOM = new Random();

    private CollectionUtils() {
    }

    public static <T> T firstOrNull(Collection<T> collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        return collection.iterator().next();
    }

    public static <T> boolean isNullOrEmpty(Collection<T> collection) {
        return collection == null || collection.isEmpty();
    }

    public static <T> T random(Collection<T> collection) {
        if (collection.size() > 0) {
            int iNextInt = RANDOM.nextInt(collection.size());
            for (T t2 : collection) {
                if (iNextInt == 0) {
                    return t2;
                }
                iNextInt--;
            }
        }
        throw new NoSuchElementException();
    }
}
