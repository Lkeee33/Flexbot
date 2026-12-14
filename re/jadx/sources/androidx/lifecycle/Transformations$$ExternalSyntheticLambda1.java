package androidx.lifecycle;

import androidx.compose.material.BackdropScaffoldKt;
import androidx.compose.ui.layout.Placeable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class Transformations$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ Transformations$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Transformations.map$lambda$0((MediatorLiveData) this.f$0, (Function1) this.f$1, obj);
            default:
                return BackdropScaffoldKt.BackdropStack$lambda$0$0$3((Placeable) this.f$0, (ArrayList) this.f$1, (Placeable.PlacementScope) obj);
        }
    }
}
