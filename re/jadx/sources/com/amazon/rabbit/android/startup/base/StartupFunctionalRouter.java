package com.amazon.rabbit.android.startup.base;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.brics.Builder;
import com.amazon.rabbit.brics.ViewRouter;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartupFunctionalRouter.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003B\u001b\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0004H\u0014R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/startup/base/StartupFunctionalRouter;", "B", "Lcom/amazon/rabbit/brics/Builder;", "Lcom/amazon/rabbit/brics/ViewRouter;", "Landroid/view/View;", "Lcom/amazon/rabbit/android/startup/base/StartupFunctionalInteractor;", "interactor", "builder", "<init>", "(Lcom/amazon/rabbit/android/startup/base/StartupFunctionalInteractor;Lcom/amazon/rabbit/brics/Builder;)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "onBind", "", "content", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StartupFunctionalRouter<B extends Builder> extends ViewRouter<View, StartupFunctionalInteractor<?>> {
    public static final int $stable = 8;
    public Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartupFunctionalRouter(StartupFunctionalInteractor<?> interactor, B builder) {
        super(interactor, builder);
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazon.rabbit.brics.ViewRouter
    public void onBind(View content) {
        Context context;
        Intrinsics.checkNotNullParameter(content, "content");
        super.onBind(content);
        View content2 = getContent();
        if (content2 == null || (context = content2.getContext()) == null) {
            throw new IllegalStateException(MetricSchema$$ExternalSyntheticOutline3.m(getClass(), "No context value in ", ", will not be able to launch activity"));
        }
        setContext(context);
        ((StartupFunctionalInteractor) getInteractor()).onBindComplete();
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }
}
