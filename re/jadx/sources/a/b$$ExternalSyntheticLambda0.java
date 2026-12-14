package a;

import app.cash.sqldelight.db.SqlPreparedStatement;
import com.amazon.flex.scheduling.analytics.metrics.UIMetric;
import com.amazon.flex.scheduling.unified.details.DetailsFragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ b$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return C0736b.a((C0739e) this.f$0, (C0736b) this.f$1, (SqlPreparedStatement) obj);
            default:
                return DetailsFragment.getButtonAction$lambda$1((DetailsFragment) this.f$0, (String) this.f$1, (UIMetric) obj);
        }
    }
}
