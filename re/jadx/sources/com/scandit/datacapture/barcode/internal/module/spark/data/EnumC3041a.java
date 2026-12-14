package com.scandit.datacapture.barcode.internal.module.spark.data;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.scandit.datacapture.barcode.internal.module.spark.data.a[], still in use, count: 1, list:
  (r0v1 com.scandit.datacapture.barcode.internal.module.spark.data.a[]) from 0x001e: INVOKE (r0v1 com.scandit.datacapture.barcode.internal.module.spark.data.a[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.spark.data.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class EnumC3041a {
    USER("user"),
    TIMEOUT("timeout");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5176a;

    static {
        EnumEntriesKt.enumEntries(enumC3041aArr);
    }

    public EnumC3041a(String str) {
        super(str, i);
        this.f5176a = str;
    }

    public static EnumC3041a valueOf(String str) {
        return (EnumC3041a) Enum.valueOf(EnumC3041a.class, str);
    }

    public static EnumC3041a[] values() {
        return (EnumC3041a[]) f5175d.clone();
    }
}
