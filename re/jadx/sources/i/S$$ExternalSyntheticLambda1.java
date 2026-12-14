package i;

import androidx.compose.material3.DateRangeInputKt;
import app.cash.sqldelight.TransactionWithoutReturn;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class S$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ S$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return S.a((List) this.f$0, (S) this.f$1, (TransactionWithoutReturn) obj);
            default:
                return DateRangeInputKt.DateRangeInputContent$lambda$7$lambda$4$lambda$3((Function2) this.f$0, (Long) this.f$1, (Long) obj);
        }
    }
}
