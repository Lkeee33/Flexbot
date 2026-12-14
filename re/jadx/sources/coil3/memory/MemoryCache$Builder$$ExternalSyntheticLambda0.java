package coil3.memory;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class MemoryCache$Builder$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ double f$0;
    public final /* synthetic */ Context f$1;

    public /* synthetic */ MemoryCache$Builder$$ExternalSyntheticLambda0(double d2, Context context) {
        this.f$0 = d2;
        this.f$1 = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Long.valueOf(MemoryCache.Builder.maxSizePercent$lambda$5$lambda$4(this.f$0, this.f$1));
    }
}
