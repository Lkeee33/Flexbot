package com.scandit.datacapture.barcode.ar.ui.annotations.statusicon;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.scandit.datacapture.barcode.ar.ui.annotations.statusicon.BarcodeArStatusIconAnnotationAnchor[], still in use, count: 1, list:
  (r0v1 com.scandit.datacapture.barcode.ar.ui.annotations.statusicon.BarcodeArStatusIconAnnotationAnchor[]) from 0x002e: INVOKE (r0v1 com.scandit.datacapture.barcode.ar.ui.annotations.statusicon.BarcodeArStatusIconAnnotationAnchor[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/scandit/datacapture/barcode/ar/ui/annotations/statusicon/BarcodeArStatusIconAnnotationAnchor;", "", "TOP", "BOTTOM", "LEFT", "RIGHT", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeArStatusIconAnnotationAnchor {
    TOP,
    BOTTOM,
    LEFT,
    RIGHT;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f3639b;

    static {
        f3639b = EnumEntriesKt.enumEntries(barcodeArStatusIconAnnotationAnchorArr);
    }

    private BarcodeArStatusIconAnnotationAnchor() {
        super(str, i);
    }

    public static EnumEntries<BarcodeArStatusIconAnnotationAnchor> getEntries() {
        return f3639b;
    }

    public static BarcodeArStatusIconAnnotationAnchor valueOf(String str) {
        return (BarcodeArStatusIconAnnotationAnchor) Enum.valueOf(BarcodeArStatusIconAnnotationAnchor.class, str);
    }

    public static BarcodeArStatusIconAnnotationAnchor[] values() {
        return (BarcodeArStatusIconAnnotationAnchor[]) f3638a.clone();
    }
}
