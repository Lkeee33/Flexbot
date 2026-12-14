package androidx.media3.common.util;

import androidx.window.embedding.ExtensionEmbeddingBackend;
import com.bugsnag.android.performance.SpanContext;
import com.google.common.base.Function;
import java.util.ArrayList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class BackgroundThreadStateHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ BackgroundThreadStateHandler$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((BackgroundThreadStateHandler) this.f$0).lambda$updateStateAsync$1((Function) this.f$1);
                break;
            case 1:
                ExtensionEmbeddingBackend.SplitListenerWrapper.accept$lambda$1((ExtensionEmbeddingBackend.SplitListenerWrapper) this.f$0, (ArrayList) this.f$1);
                break;
            default:
                SpanContext.DefaultImpls.wrap$lambda$0((SpanContext) this.f$0, (Runnable) this.f$1);
                break;
        }
    }
}
