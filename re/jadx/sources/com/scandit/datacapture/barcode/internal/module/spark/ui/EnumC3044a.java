package com.scandit.datacapture.barcode.internal.module.spark.ui;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.scandit.datacapture.barcode.internal.module.spark.ui.a[], still in use, count: 1, list:
  (r0v1 com.scandit.datacapture.barcode.internal.module.spark.ui.a[]) from 0x0077: INVOKE (r0v1 com.scandit.datacapture.barcode.internal.module.spark.ui.a[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)]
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
/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.spark.ui.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class EnumC3044a {
    TOUCH_DOWN,
    CLICK,
    DRAG_UP,
    DRAG_RIGHT,
    DRAG_DOWN,
    DRAG_LEFT,
    LONG_PRESS_STARTED,
    LONG_PRESS_FINISHED,
    MOVE_STARTED,
    MOVE_FINISHED,
    TOUCH_UP;

    static {
        EnumEntriesKt.enumEntries(enumC3044aArr);
    }

    public EnumC3044a() {
        super(str, i);
    }

    public static EnumC3044a valueOf(String str) {
        return (EnumC3044a) Enum.valueOf(EnumC3044a.class, str);
    }

    public static EnumC3044a[] values() {
        return (EnumC3044a[]) f5286l.clone();
    }
}
