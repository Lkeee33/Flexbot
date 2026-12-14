package software.amazon.app.platform.scope.coroutine;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;
import software.amazon.app.platform.scope.Scoped;

/* JADX INFO: compiled from: CoroutineScopeScoped.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class CoroutineScopeScoped implements CoroutineScope, Scoped {
    public final CoroutineContext coroutineContext;
    public final CoroutineName parentName;

    public CoroutineScopeScoped(CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.coroutineContext = coroutineContext;
        CoroutineContext.Element element = coroutineContext.get(CoroutineName.Key);
        if (element == null) {
            throw new IllegalArgumentException("Expected the coroutine context to have a name.");
        }
        this.parentName = (CoroutineName) element;
    }

    public static /* synthetic */ CoroutineScope createChild$default(CoroutineScopeScoped coroutineScopeScoped, CoroutineContext coroutineContext, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return coroutineScopeScoped.createChild(coroutineContext);
    }

    public final CoroutineScope createChild(CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        CoroutineName coroutineName = (CoroutineName) coroutineContext.get(CoroutineName.Key);
        if (coroutineName == null) {
            coroutineName = new CoroutineName(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(this.parentName.name, "-child"));
        }
        CoroutineContext coroutineContext2 = this.coroutineContext;
        return CoroutineScopeKt.CoroutineScope(coroutineContext2.plus(coroutineContext).plus(JobKt.Job(JobKt.getJob(coroutineContext2))).plus(coroutineName));
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // software.amazon.app.platform.scope.Scoped
    public final void onExitScope() {
        JobKt__JobKt.cancel$default(this.coroutineContext, (CancellationException) null, 1, (Object) null);
    }
}
