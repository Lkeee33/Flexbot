package software.amazon.app.platform.presenter.molecule;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.molecule.RecompositionMode;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MoleculeScope.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 0)
public final class MoleculeScope {
    public static final int $stable = 8;
    public final CoroutineScope coroutineScope;
    public final RecompositionMode recompositionMode;

    public MoleculeScope(CoroutineScope coroutineScope, RecompositionMode recompositionMode) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(recompositionMode, "recompositionMode");
        this.coroutineScope = coroutineScope;
        this.recompositionMode = recompositionMode;
    }
}
