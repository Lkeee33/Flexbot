package androidx.navigation3.scene;

import androidx.compose.runtime.Immutable;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: SceneStrategy.kt */
/* JADX INFO: loaded from: classes22.dex */
@Immutable
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0017\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/navigation3/scene/SceneStrategyScope;", ExifInterface.GPS_DIRECTION_TRUE, "", "onBack", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "()V", "getOnBack", "()Lkotlin/jvm/functions/Function0;", "navigation3-ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SceneStrategyScope<T> {
    public static final int $stable = 0;
    private final Function0<Unit> onBack;

    public SceneStrategyScope() {
        this(new SceneStrategyScope$$ExternalSyntheticLambda0(0));
    }

    public SceneStrategyScope(Function0<Unit> function0) {
        this.onBack = function0;
    }

    public final Function0<Unit> getOnBack() {
        return this.onBack;
    }
}
