package com.scandit.datacapture.barcode.find.ui;

import com.eze.api.EzeAPIConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.scandit.datacapture.barcode.find.ui.ScreenSizeCategory[], still in use, count: 1, list:
  (r0v1 com.scandit.datacapture.barcode.find.ui.ScreenSizeCategory[]) from 0x002a: INVOKE (r0v1 com.scandit.datacapture.barcode.find.ui.ScreenSizeCategory[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/scandit/datacapture/barcode/find/ui/ScreenSizeCategory;", "", "", "toJson", "()Ljava/lang/String;", "Companion", "SMALL", "MID", "LARGE", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class ScreenSizeCategory {
    SMALL("small"),
    MID(EzeAPIConstants.KEY_MID),
    LARGE("large");


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f3997c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3998a;

    static {
        f3997c = EnumEntriesKt.enumEntries(new ScreenSizeCategory[]{r0, r1, r2});
    }

    private ScreenSizeCategory(String str) {
        super(str, i);
        this.f3998a = str;
    }

    public static EnumEntries<ScreenSizeCategory> getEntries() {
        return f3997c;
    }

    public static ScreenSizeCategory valueOf(String str) {
        return (ScreenSizeCategory) Enum.valueOf(ScreenSizeCategory.class, str);
    }

    public static ScreenSizeCategory[] values() {
        return (ScreenSizeCategory[]) f3996b.clone();
    }

    /* JADX INFO: renamed from: toJson, reason: from getter */
    public final String getF3998a() {
        return this.f3998a;
    }
}
