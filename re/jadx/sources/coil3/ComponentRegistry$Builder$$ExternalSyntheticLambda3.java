package coil3;

import coil3.fetch.Fetcher;
import com.amazon.flex.scheduling.coachmarks.InMemoryCoachmarkStore;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ComponentRegistry$Builder$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ComponentRegistry$Builder$$ExternalSyntheticLambda3(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ComponentRegistry.Builder.add$lambda$8$lambda$7((Fetcher.Factory) this.f$0, (KClass) this.f$1);
            default:
                return InMemoryCoachmarkStore.invalidate$lambda$0((InMemoryCoachmarkStore) this.f$0, (String) this.f$1);
        }
    }
}
