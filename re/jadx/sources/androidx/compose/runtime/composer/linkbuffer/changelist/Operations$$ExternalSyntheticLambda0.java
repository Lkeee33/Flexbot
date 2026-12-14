package androidx.compose.runtime.composer.linkbuffer.changelist;

import com.amazon.flex.scheduling.shared.models.Either;
import com.amazon.flex.scheduling.unified.reserve.data.ReserveNowGraphQLDataSource;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class Operations$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ Operations$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Operations.toCollectionString$lambda$0((Operations) this.f$0, (String) this.f$1, obj);
            case 1:
                return ReserveNowGraphQLDataSource.query$lambda$2((ReserveNowGraphQLDataSource) this.f$0, (Either.Left) this.f$1, (Exception) obj);
            default:
                return MutexImpl.CancellableContinuationWithOwner.resume$lambda$6((MutexImpl) this.f$0, (MutexImpl.CancellableContinuationWithOwner) this.f$1, (Throwable) obj);
        }
    }
}
