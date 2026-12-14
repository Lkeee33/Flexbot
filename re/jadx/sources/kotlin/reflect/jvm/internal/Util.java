package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: classes20.dex */
public final class Util {
    public static Object getEnumConstantByName(Class<? extends Enum<?>> cls, String str) {
        return Enum.valueOf(cls, str);
    }
}
