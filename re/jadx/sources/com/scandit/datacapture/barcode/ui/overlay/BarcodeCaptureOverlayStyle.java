package com.scandit.datacapture.barcode.ui.overlay;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.scandit.datacapture.barcode.ui.overlay.BarcodeCaptureOverlayStyle[], still in use, count: 1, list:
  (r0v1 com.scandit.datacapture.barcode.ui.overlay.BarcodeCaptureOverlayStyle[]) from 0x000d: INVOKE (r0v1 com.scandit.datacapture.barcode.ui.overlay.BarcodeCaptureOverlayStyle[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
@Deprecated
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002¨\u0006\u0003"}, d2 = {"Lcom/scandit/datacapture/barcode/ui/overlay/BarcodeCaptureOverlayStyle;", "", "FRAME", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeCaptureOverlayStyle {
    FRAME;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f5803b;

    static {
        f5803b = EnumEntriesKt.enumEntries(barcodeCaptureOverlayStyleArr);
    }

    private BarcodeCaptureOverlayStyle() {
        super("FRAME", 0);
    }

    public static EnumEntries<BarcodeCaptureOverlayStyle> getEntries() {
        return f5803b;
    }

    public static BarcodeCaptureOverlayStyle valueOf(String str) {
        return (BarcodeCaptureOverlayStyle) Enum.valueOf(BarcodeCaptureOverlayStyle.class, str);
    }

    public static BarcodeCaptureOverlayStyle[] values() {
        return (BarcodeCaptureOverlayStyle[]) f5802a.clone();
    }
}
