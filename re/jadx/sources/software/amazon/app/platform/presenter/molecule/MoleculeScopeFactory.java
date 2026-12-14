package software.amazon.app.platform.presenter.molecule;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MoleculeScopeFactory.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface MoleculeScopeFactory {
    static /* synthetic */ MoleculeScope createMoleculeScopeFromCoroutineScope$default(MoleculeScopeFactory moleculeScopeFactory, CoroutineScope coroutineScope, CoroutineContext coroutineContext, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMoleculeScopeFromCoroutineScope");
        }
        if ((i2 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return moleculeScopeFactory.createMoleculeScopeFromCoroutineScope(coroutineScope, coroutineContext);
    }

    MoleculeScope createMoleculeScope();

    MoleculeScope createMoleculeScopeFromCoroutineScope(CoroutineScope coroutineScope, CoroutineContext coroutineContext);
}
