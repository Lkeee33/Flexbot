package com.google.common.base;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes12.dex */
public final class Preconditions {
    private Preconditions() {
    }

    private static String badElementIndex(int i2, int i3, String str) {
        if (i2 < 0) {
            return Strings.lenientFormat("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return Strings.lenientFormat("%s (%s) must be less than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i3, "negative size: "));
    }

    private static String badPositionIndex(int i2, int i3, String str) {
        if (i2 < 0) {
            return Strings.lenientFormat("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return Strings.lenientFormat("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i3, "negative size: "));
    }

    private static String badPositionIndexes(int i2, int i3, int i4) {
        if (i2 < 0 || i2 > i4) {
            return badPositionIndex(i2, i4, "start index");
        }
        return (i3 < 0 || i3 > i4) ? badPositionIndex(i3, i4, "end index") : Strings.lenientFormat("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
    }

    public static void checkArgument(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    public static void checkArgument(boolean z2, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.stringValueOf(obj));
        }
    }

    public static void checkArgument(boolean z2, String str, char c2) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Character.valueOf(c2)));
        }
    }

    public static void checkArgument(boolean z2, String str, char c2, char c3) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Character.valueOf(c2), Character.valueOf(c3)));
        }
    }

    public static void checkArgument(boolean z2, String str, char c2, int i2) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Character.valueOf(c2), Integer.valueOf(i2)));
        }
    }

    public static void checkArgument(boolean z2, String str, char c2, long j2) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Character.valueOf(c2), Long.valueOf(j2)));
        }
    }

    public static void checkArgument(boolean z2, String str, char c2, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.lenientFormat(str, Character.valueOf(c2), obj));
        }
    }

    public static void checkArgument(boolean z2, String str, int i2) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Integer.valueOf(i2)));
        }
    }

    public static void checkArgument(boolean z2, String str, int i2, char c2) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Integer.valueOf(i2), Character.valueOf(c2)));
        }
    }

    public static void checkArgument(boolean z2, String str, int i2, int i3) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Integer.valueOf(i2), Integer.valueOf(i3)));
        }
    }

    public static void checkArgument(boolean z2, String str, int i2, long j2) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Integer.valueOf(i2), Long.valueOf(j2)));
        }
    }

    public static void checkArgument(boolean z2, String str, int i2, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.lenientFormat(str, Integer.valueOf(i2), obj));
        }
    }

    public static void checkArgument(boolean z2, String str, long j2) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Long.valueOf(j2)));
        }
    }

    public static void checkArgument(boolean z2, String str, long j2, char c2) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Long.valueOf(j2), Character.valueOf(c2)));
        }
    }

    public static void checkArgument(boolean z2, String str, long j2, int i2) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Long.valueOf(j2), Integer.valueOf(i2)));
        }
    }

    public static void checkArgument(boolean z2, String str, long j2, long j3) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Long.valueOf(j2), Long.valueOf(j3)));
        }
    }

    public static void checkArgument(boolean z2, String str, long j2, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.lenientFormat(str, Long.valueOf(j2), obj));
        }
    }

    public static void checkArgument(boolean z2, String str, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.lenientFormat(str, obj));
        }
    }

    public static void checkArgument(boolean z2, String str, Object obj, char c2) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.lenientFormat(str, obj, Character.valueOf(c2)));
        }
    }

    public static void checkArgument(boolean z2, String str, Object obj, int i2) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.lenientFormat(str, obj, Integer.valueOf(i2)));
        }
    }

    public static void checkArgument(boolean z2, String str, Object obj, long j2) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.lenientFormat(str, obj, Long.valueOf(j2)));
        }
    }

    public static void checkArgument(boolean z2, String str, Object obj, Object obj2) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.lenientFormat(str, obj, obj2));
        }
    }

    public static void checkArgument(boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.lenientFormat(str, obj, obj2, obj3));
        }
    }

    public static void checkArgument(boolean z2, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.lenientFormat(str, obj, obj2, obj3, obj4));
        }
    }

    public static void checkArgument(boolean z2, String str, Object... objArr) {
        if (!z2) {
            throw new IllegalArgumentException(Platform.lenientFormat(str, objArr));
        }
    }

    public static int checkElementIndex(int i2, int i3) {
        return checkElementIndex(i2, i3, "index");
    }

    public static int checkElementIndex(int i2, int i3, String str) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(badElementIndex(i2, i3, str));
        }
        return i2;
    }

    public static <T> T checkNotNull(T t2) {
        t2.getClass();
        return t2;
    }

    public static <T> T checkNotNull(T t2, Object obj) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.stringValueOf(obj));
    }

    public static <T> T checkNotNull(T t2, String str, char c2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Character.valueOf(c2)));
    }

    public static <T> T checkNotNull(T t2, String str, char c2, char c3) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Character.valueOf(c2), Character.valueOf(c3)));
    }

    public static <T> T checkNotNull(T t2, String str, char c2, int i2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Character.valueOf(c2), Integer.valueOf(i2)));
    }

    public static <T> T checkNotNull(T t2, String str, char c2, long j2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Character.valueOf(c2), Long.valueOf(j2)));
    }

    public static <T> T checkNotNull(T t2, String str, char c2, Object obj) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.lenientFormat(str, Character.valueOf(c2), obj));
    }

    public static <T> T checkNotNull(T t2, String str, int i2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Integer.valueOf(i2)));
    }

    public static <T> T checkNotNull(T t2, String str, int i2, char c2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Integer.valueOf(i2), Character.valueOf(c2)));
    }

    public static <T> T checkNotNull(T t2, String str, int i2, int i3) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    public static <T> T checkNotNull(T t2, String str, int i2, long j2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Integer.valueOf(i2), Long.valueOf(j2)));
    }

    public static <T> T checkNotNull(T t2, String str, int i2, Object obj) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.lenientFormat(str, Integer.valueOf(i2), obj));
    }

    public static <T> T checkNotNull(T t2, String str, long j2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Long.valueOf(j2)));
    }

    public static <T> T checkNotNull(T t2, String str, long j2, char c2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Long.valueOf(j2), Character.valueOf(c2)));
    }

    public static <T> T checkNotNull(T t2, String str, long j2, int i2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Long.valueOf(j2), Integer.valueOf(i2)));
    }

    public static <T> T checkNotNull(T t2, String str, long j2, long j3) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Long.valueOf(j2), Long.valueOf(j3)));
    }

    public static <T> T checkNotNull(T t2, String str, long j2, Object obj) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.lenientFormat(str, Long.valueOf(j2), obj));
    }

    public static <T> T checkNotNull(T t2, String str, Object obj) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.lenientFormat(str, obj));
    }

    public static <T> T checkNotNull(T t2, String str, Object obj, char c2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.lenientFormat(str, obj, Character.valueOf(c2)));
    }

    public static <T> T checkNotNull(T t2, String str, Object obj, int i2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.lenientFormat(str, obj, Integer.valueOf(i2)));
    }

    public static <T> T checkNotNull(T t2, String str, Object obj, long j2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.lenientFormat(str, obj, Long.valueOf(j2)));
    }

    public static <T> T checkNotNull(T t2, String str, Object obj, Object obj2) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.lenientFormat(str, obj, obj2));
    }

    public static <T> T checkNotNull(T t2, String str, Object obj, Object obj2, Object obj3) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.lenientFormat(str, obj, obj2, obj3));
    }

    public static <T> T checkNotNull(T t2, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.lenientFormat(str, obj, obj2, obj3, obj4));
    }

    public static <T> T checkNotNull(T t2, String str, Object... objArr) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(Platform.lenientFormat(str, objArr));
    }

    public static int checkPositionIndex(int i2, int i3) {
        return checkPositionIndex(i2, i3, "index");
    }

    public static int checkPositionIndex(int i2, int i3, String str) {
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(badPositionIndex(i2, i3, str));
        }
        return i2;
    }

    public static void checkPositionIndexes(int i2, int i3, int i4) {
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            throw new IndexOutOfBoundsException(badPositionIndexes(i2, i3, i4));
        }
    }

    public static void checkState(boolean z2) {
        if (!z2) {
            throw new IllegalStateException();
        }
    }

    public static void checkState(boolean z2, Object obj) {
        if (!z2) {
            throw new IllegalStateException(Platform.stringValueOf(obj));
        }
    }

    public static void checkState(boolean z2, String str, char c2) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Character.valueOf(c2)));
        }
    }

    public static void checkState(boolean z2, String str, char c2, char c3) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Character.valueOf(c2), Character.valueOf(c3)));
        }
    }

    public static void checkState(boolean z2, String str, char c2, int i2) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Character.valueOf(c2), Integer.valueOf(i2)));
        }
    }

    public static void checkState(boolean z2, String str, char c2, long j2) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Character.valueOf(c2), Long.valueOf(j2)));
        }
    }

    public static void checkState(boolean z2, String str, char c2, Object obj) {
        if (!z2) {
            throw new IllegalStateException(Platform.lenientFormat(str, Character.valueOf(c2), obj));
        }
    }

    public static void checkState(boolean z2, String str, int i2) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Integer.valueOf(i2)));
        }
    }

    public static void checkState(boolean z2, String str, int i2, char c2) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Integer.valueOf(i2), Character.valueOf(c2)));
        }
    }

    public static void checkState(boolean z2, String str, int i2, int i3) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Integer.valueOf(i2), Integer.valueOf(i3)));
        }
    }

    public static void checkState(boolean z2, String str, int i2, long j2) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Integer.valueOf(i2), Long.valueOf(j2)));
        }
    }

    public static void checkState(boolean z2, String str, int i2, Object obj) {
        if (!z2) {
            throw new IllegalStateException(Platform.lenientFormat(str, Integer.valueOf(i2), obj));
        }
    }

    public static void checkState(boolean z2, String str, long j2) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Long.valueOf(j2)));
        }
    }

    public static void checkState(boolean z2, String str, long j2, char c2) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Long.valueOf(j2), Character.valueOf(c2)));
        }
    }

    public static void checkState(boolean z2, String str, long j2, int i2) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Long.valueOf(j2), Integer.valueOf(i2)));
        }
    }

    public static void checkState(boolean z2, String str, long j2, long j3) {
        if (!z2) {
            throw new IllegalStateException(Strings.lenientFormat(str, Long.valueOf(j2), Long.valueOf(j3)));
        }
    }

    public static void checkState(boolean z2, String str, long j2, Object obj) {
        if (!z2) {
            throw new IllegalStateException(Platform.lenientFormat(str, Long.valueOf(j2), obj));
        }
    }

    public static void checkState(boolean z2, String str, Object obj) {
        if (!z2) {
            throw new IllegalStateException(Platform.lenientFormat(str, obj));
        }
    }

    public static void checkState(boolean z2, String str, Object obj, char c2) {
        if (!z2) {
            throw new IllegalStateException(Platform.lenientFormat(str, obj, Character.valueOf(c2)));
        }
    }

    public static void checkState(boolean z2, String str, Object obj, int i2) {
        if (!z2) {
            throw new IllegalStateException(Platform.lenientFormat(str, obj, Integer.valueOf(i2)));
        }
    }

    public static void checkState(boolean z2, String str, Object obj, long j2) {
        if (!z2) {
            throw new IllegalStateException(Platform.lenientFormat(str, obj, Long.valueOf(j2)));
        }
    }

    public static void checkState(boolean z2, String str, Object obj, Object obj2) {
        if (!z2) {
            throw new IllegalStateException(Platform.lenientFormat(str, obj, obj2));
        }
    }

    public static void checkState(boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z2) {
            throw new IllegalStateException(Platform.lenientFormat(str, obj, obj2, obj3));
        }
    }

    public static void checkState(boolean z2, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (!z2) {
            throw new IllegalStateException(Platform.lenientFormat(str, obj, obj2, obj3, obj4));
        }
    }

    public static void checkState(boolean z2, String str, Object... objArr) {
        if (!z2) {
            throw new IllegalStateException(Platform.lenientFormat(str, objArr));
        }
    }
}
