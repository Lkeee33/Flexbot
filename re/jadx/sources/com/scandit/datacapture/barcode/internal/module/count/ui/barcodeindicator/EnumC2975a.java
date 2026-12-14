package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.a[], still in use, count: 1, list:
  (r0v1 com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.a[]) from 0x0024: INVOKE (r0v1 com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.a[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)]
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
/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class EnumC2975a {
    BRUSH,
    RESOURCE,
    BRUSHABLE_RESOURCE;

    static {
        EnumEntriesKt.enumEntries(enumC2975aArr);
    }

    public EnumC2975a() {
        super(str, i);
    }

    public static EnumC2975a valueOf(String str) {
        return (EnumC2975a) Enum.valueOf(EnumC2975a.class, str);
    }

    public static EnumC2975a[] values() {
        return (EnumC2975a[]) f4347d.clone();
    }
}
