package app.cash.molecule;

import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: platform.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class PlatformKt {
    public static final SnapshotNotifier defaultSnapshotNotifier() {
        Object objM21538constructorimpl;
        String property = System.getProperty("app.cash.molecule.snapshotNotifier");
        if (property != null) {
            try {
                Result.Companion companion = Result.Companion;
                objM21538constructorimpl = Result.m21538constructorimpl(SnapshotNotifier.valueOf(property));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
                objM21538constructorimpl = null;
            }
            SnapshotNotifier snapshotNotifier = (SnapshotNotifier) objM21538constructorimpl;
            if (snapshotNotifier != null) {
                return snapshotNotifier;
            }
        }
        return SnapshotNotifier.WhileActive;
    }
}
