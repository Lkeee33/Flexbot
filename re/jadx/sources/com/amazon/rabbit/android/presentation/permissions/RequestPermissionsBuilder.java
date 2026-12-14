package com.amazon.rabbit.android.presentation.permissions;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.brics.ViewBuilder;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestPermissionsBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsBuilder;", "Lcom/amazon/rabbit/brics/ViewBuilder;", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onCreateView", "parent", "Landroid/view/ViewGroup;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsRouter;", "contract", "Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsContract;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RequestPermissionsBuilder implements ViewBuilder<RequestPermissionsView> {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public RequestPermissionsBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final RequestPermissionsRouter build(RequestPermissionsContract contract, TaskListener taskListener) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        DaggerAndroid.inject(this);
        RequestPermissionsInteractor requestPermissionsInteractor = new RequestPermissionsInteractor(contract);
        RequestPermissionsRouter requestPermissionsRouter = new RequestPermissionsRouter(requestPermissionsInteractor, this, contract, taskListener, this.context);
        requestPermissionsInteractor.setListener$app_StandaloneDefaultPermProdRelease(requestPermissionsRouter);
        return requestPermissionsRouter;
    }

    @Override // com.amazon.rabbit.brics.ViewBuilder
    public RequestPermissionsView onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new RequestPermissionsView(context);
    }
}
