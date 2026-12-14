package r;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.Serializable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 r.w0[], still in use, count: 1, list:
  (r0v1 r.w0[]) from 0x001a: INVOKE (r0v1 r.w0[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)]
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
/* JADX INFO: renamed from: r.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes21.dex */
@Serializable
public final class EnumC3731w0 {
    f9893b,
    f9894c;

    public static final C3729v0 Companion;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f9892a;

    static {
        EnumEntriesKt.enumEntries(enumC3731w0Arr);
        Companion = new C3729v0();
        f9892a = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new w0$$ExternalSyntheticLambda0(0));
    }

    public EnumC3731w0() {
        super(str, i);
    }

    public static EnumC3731w0 valueOf(String str) {
        return (EnumC3731w0) Enum.valueOf(EnumC3731w0.class, str);
    }

    public static EnumC3731w0[] values() {
        return (EnumC3731w0[]) f9895d.clone();
    }
}
