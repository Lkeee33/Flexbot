package org.locationtech.jts.util;

/* JADX INFO: loaded from: classes21.dex */
public class Assert {
    public static void equals(Object obj, Object obj2) {
        equals(obj, obj2, null);
    }

    public static void equals(Object obj, Object obj2, String str) {
        if (obj2.equals(obj)) {
            return;
        }
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(obj);
        sb.append(" but encountered ");
        sb.append(obj2);
        sb.append(str != null ? ": ".concat(str) : "");
        throw new AssertionFailedException(sb.toString());
    }

    public static void isTrue(boolean z2) {
        isTrue(z2, null);
    }

    public static void isTrue(boolean z2, String str) {
        if (z2) {
            return;
        }
        if (str != null) {
            throw new AssertionFailedException(str);
        }
        throw new AssertionFailedException();
    }

    public static void shouldNeverReachHere() {
        shouldNeverReachHere(null);
    }

    public static void shouldNeverReachHere(String str) {
        StringBuilder sb = new StringBuilder("Should never reach here");
        sb.append(str != null ? ": ".concat(str) : "");
        throw new AssertionFailedException(sb.toString());
    }
}
