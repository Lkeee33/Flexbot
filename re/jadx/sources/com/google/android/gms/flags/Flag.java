package com.google.android.gms.flags;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class Flag<T> {
    public final T zzf;

    @Deprecated
    public static class BooleanFlag extends Flag<Boolean> {
    }

    @Deprecated
    public static class IntegerFlag extends Flag<Integer> {
    }

    @Deprecated
    public static class LongFlag extends Flag<Long> {
    }

    @Deprecated
    public static class StringFlag extends Flag<String> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Flag(Object obj) {
        this.zzf = obj;
        Singletons.flagRegistry().zzg.add(this);
    }

    @Deprecated
    public static BooleanFlag define(int i2, String str, Boolean bool) {
        return new BooleanFlag(bool);
    }

    @Deprecated
    public static IntegerFlag define(int i2, String str, int i3) {
        return new IntegerFlag(Integer.valueOf(i3));
    }

    @Deprecated
    public static LongFlag define(int i2, String str, long j2) {
        return new LongFlag(Long.valueOf(j2));
    }

    @Deprecated
    public static StringFlag define(int i2, String str, String str2) {
        return new StringFlag(str2);
    }
}
