package com.scandit.datacapture.barcode.ar.ui.annotations.info;

import android.content.Context;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationWidthPreset[], still in use, count: 1, list:
  (r0v1 com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationWidthPreset[]) from 0x0024: INVOKE (r0v1 com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationWidthPreset[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u000f\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/scandit/datacapture/barcode/ar/ui/annotations/info/BarcodeArInfoAnnotationWidthPreset;", "", "", "toPixels$scandit_barcode_capture", "()I", "toPixels", "", "toPaddingAndCornerRadius$scandit_barcode_capture", "()F", "toPaddingAndCornerRadius", "SMALL", "MEDIUM", "LARGE", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeArInfoAnnotationWidthPreset {
    SMALL,
    MEDIUM,
    LARGE;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f3620b;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BarcodeArInfoAnnotationWidthPreset.values().length];
            try {
                iArr[BarcodeArInfoAnnotationWidthPreset.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BarcodeArInfoAnnotationWidthPreset.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BarcodeArInfoAnnotationWidthPreset.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        f3620b = EnumEntriesKt.enumEntries(barcodeArInfoAnnotationWidthPresetArr);
    }

    private BarcodeArInfoAnnotationWidthPreset() {
        super(str, i);
    }

    public static EnumEntries<BarcodeArInfoAnnotationWidthPreset> getEntries() {
        return f3620b;
    }

    public static BarcodeArInfoAnnotationWidthPreset valueOf(String str) {
        return (BarcodeArInfoAnnotationWidthPreset) Enum.valueOf(BarcodeArInfoAnnotationWidthPreset.class, str);
    }

    public static BarcodeArInfoAnnotationWidthPreset[] values() {
        return (BarcodeArInfoAnnotationWidthPreset[]) f3619a.clone();
    }

    public final float toPaddingAndCornerRadius$scandit_barcode_capture() {
        float f2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            f2 = 8.0f;
        } else if (i2 == 2) {
            f2 = 12.0f;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f2 = 16.0f;
        }
        return PixelExtensionsKt.pxFromDp$default(f2, (Context) null, 1, (Object) null);
    }

    public final int toPixels$scandit_barcode_capture() {
        int i2;
        int i3 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i3 == 1) {
            i2 = 56;
        } else if (i3 == 2) {
            i2 = 120;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = 200;
        }
        return PixelExtensionsKt.pxFromDp$default(i2, (Context) null, 1, (Object) null);
    }
}
