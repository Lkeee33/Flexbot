package com.scandit.datacapture.barcode.count.ui.view;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.scandit.datacapture.barcode.count.ui.view.BarcodeCountViewStyle[], still in use, count: 1, list:
  (r0v1 com.scandit.datacapture.barcode.count.ui.view.BarcodeCountViewStyle[]) from 0x001a: INVOKE (r0v1 com.scandit.datacapture.barcode.count.ui.view.BarcodeCountViewStyle[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/barcode/count/ui/view/BarcodeCountViewStyle;", "", "DOT", "ICON", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeCountViewStyle {
    DOT,
    ICON;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f3961b;

    static {
        f3961b = EnumEntriesKt.enumEntries(barcodeCountViewStyleArr);
    }

    private BarcodeCountViewStyle() {
        super(str, i);
    }

    public static EnumEntries<BarcodeCountViewStyle> getEntries() {
        return f3961b;
    }

    public static BarcodeCountViewStyle valueOf(String str) {
        return (BarcodeCountViewStyle) Enum.valueOf(BarcodeCountViewStyle.class, str);
    }

    public static BarcodeCountViewStyle[] values() {
        return (BarcodeCountViewStyle[]) f3960a.clone();
    }
}
