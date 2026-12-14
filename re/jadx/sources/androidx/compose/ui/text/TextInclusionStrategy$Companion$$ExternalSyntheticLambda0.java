package androidx.compose.ui.text;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.vector.PathBuilder;
import com.amazon.lastmile.app.platform.scope.ondutysession.InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.rabbit.android.log.RLog;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class TextInclusionStrategy$Companion$$ExternalSyntheticLambda0 implements TextInclusionStrategy {
    public static CoroutineDispatcher m(InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent injectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent) {
        return injectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent.getParentComponent().getParentComponent().provideIoCoroutineDispatcher();
    }

    public static void m(PathBuilder pathBuilder, float f2, float f3, float f4, float f5) {
        pathBuilder.moveTo(f2, f3);
        pathBuilder.horizontalLineToRelative(f4);
        pathBuilder.verticalLineToRelative(f5);
    }

    public static void m(String str, String str2, String str3, Throwable th, String str4) {
        RLog.e(str4, str + str2 + str3, th);
    }

    @Override // androidx.compose.ui.text.TextInclusionStrategy
    public boolean isIncluded(Rect rect, Rect rect2) {
        return rect.overlaps(rect2);
    }
}
