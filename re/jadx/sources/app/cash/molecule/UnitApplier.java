package app.cash.molecule;

import androidx.compose.runtime.AbstractApplier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: molecule.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lapp/cash/molecule/UnitApplier;", "Landroidx/compose/runtime/AbstractApplier;", "", "<init>", "()V", "molecule-runtime_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UnitApplier extends AbstractApplier<Unit> {
    public static final UnitApplier INSTANCE = new UnitApplier();

    private UnitApplier() {
        super(Unit.INSTANCE);
    }

    @Override // androidx.compose.runtime.Applier
    public final void insertBottomUp(int i2, Object obj) {
        Unit instance = (Unit) obj;
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // androidx.compose.runtime.Applier
    public final void insertTopDown(int i2, Object obj) {
        Unit instance = (Unit) obj;
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // androidx.compose.runtime.Applier
    public final void move(int i2, int i3, int i4) {
    }

    @Override // androidx.compose.runtime.AbstractApplier
    public final void onClear() {
    }

    @Override // androidx.compose.runtime.Applier
    public final void remove(int i2, int i3) {
    }
}
