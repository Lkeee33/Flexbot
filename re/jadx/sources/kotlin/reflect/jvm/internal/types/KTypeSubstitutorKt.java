package kotlin.reflect.jvm.internal.types;

import kotlin.reflect.KVariance;

/* JADX INFO: compiled from: KTypeSubstitutor.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class KTypeSubstitutorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final KVariance intersectWith(KVariance kVariance, KVariance kVariance2) {
        KVariance kVariance3 = KVariance.INVARIANT;
        if (kVariance == kVariance3) {
            return kVariance2;
        }
        if (kVariance2 == kVariance3 || kVariance == kVariance2) {
            return kVariance;
        }
        throw new IllegalStateException("CONFLICTING_PROJECTION");
    }
}
