package coil3.network.okhttp;

import androidx.compose.material3.ModalBottomSheetKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class OkHttpNetworkFetcher$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function0 f$0;

    public /* synthetic */ OkHttpNetworkFetcher$$ExternalSyntheticLambda0(int i2, Function0 function0) {
        this.$r8$classId = i2;
        this.f$0 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        Function0 function0 = this.f$0;
        switch (i2) {
            case 0:
                return OkHttpNetworkFetcher.OkHttpNetworkFetcherFactory$lambda$6(function0);
            default:
                return Boolean.valueOf(ModalBottomSheetKt.Scrim_KTwxG1Y$lambda$31$lambda$30$lambda$29(function0));
        }
    }
}
