package com.scandit.datacapture.core.ui.icon;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v22 com.scandit.datacapture.core.ui.icon.ScanditIconType[], still in use, count: 1, list:
  (r0v22 com.scandit.datacapture.core.ui.icon.ScanditIconType[]) from 0x0112: INVOKE (r0v22 com.scandit.datacapture.core.ui.icon.ScanditIconType[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/scandit/datacapture/core/ui/icon/ScanditIconType;", "", "TO_PICK", "CHECKMARK", "X_MARK", "QUESTION_MARK", "EXCLAMATION_MARK", "WRONG_ITEM", "LOW_STOCK", "INSPECT_ITEM", "EXPIRED_ITEM", "FRAGILE_ITEM", "STAR_FILLED", "STAR_HALF_FILLED", "STAR_OUTLINED", "ARROW_RIGHT", "ARROW_LEFT", "ARROW_UP", "ARROW_DOWN", "CHEVRON_RIGHT", "CHEVRON_DOWN", "CHEVRON_UP", "CHEVRON_LEFT", "PRINT", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class ScanditIconType {
    TO_PICK,
    CHECKMARK,
    X_MARK,
    QUESTION_MARK,
    EXCLAMATION_MARK,
    WRONG_ITEM,
    LOW_STOCK,
    INSPECT_ITEM,
    EXPIRED_ITEM,
    FRAGILE_ITEM,
    STAR_FILLED,
    STAR_HALF_FILLED,
    STAR_OUTLINED,
    ARROW_RIGHT,
    ARROW_LEFT,
    ARROW_UP,
    ARROW_DOWN,
    CHEVRON_RIGHT,
    CHEVRON_DOWN,
    CHEVRON_UP,
    CHEVRON_LEFT,
    PRINT;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f7554b;

    static {
        f7554b = EnumEntriesKt.enumEntries(scanditIconTypeArr);
    }

    private ScanditIconType() {
        super(str, i);
    }

    public static EnumEntries<ScanditIconType> getEntries() {
        return f7554b;
    }

    public static ScanditIconType valueOf(String str) {
        return (ScanditIconType) Enum.valueOf(ScanditIconType.class, str);
    }

    public static ScanditIconType[] values() {
        return (ScanditIconType[]) f7553a.clone();
    }
}
