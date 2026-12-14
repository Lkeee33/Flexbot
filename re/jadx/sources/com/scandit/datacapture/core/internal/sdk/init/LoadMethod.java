package com.scandit.datacapture.core.internal.sdk.init;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.scandit.datacapture.core.internal.sdk.init.LoadMethod[], still in use, count: 1, list:
  (r0v1 com.scandit.datacapture.core.internal.sdk.init.LoadMethod[]) from 0x002e: INVOKE (r0v1 com.scandit.datacapture.core.internal.sdk.init.LoadMethod[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/init/LoadMethod;", "", "BY_SO_NAME", "FROM_LOCAL_LIB_FOLDER", "FROM_APK_EXTRACTION", "FROM_DIRECT_ARM64_LIB_FOLDER", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class LoadMethod {
    BY_SO_NAME,
    FROM_LOCAL_LIB_FOLDER,
    FROM_APK_EXTRACTION,
    FROM_DIRECT_ARM64_LIB_FOLDER;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f7063b;

    static {
        f7063b = EnumEntriesKt.enumEntries(loadMethodArr);
    }

    private LoadMethod() {
        super(str, i);
    }

    public static EnumEntries<LoadMethod> getEntries() {
        return f7063b;
    }

    public static LoadMethod valueOf(String str) {
        return (LoadMethod) Enum.valueOf(LoadMethod.class, str);
    }

    public static LoadMethod[] values() {
        return (LoadMethod[]) f7062a.clone();
    }
}
