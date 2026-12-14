package com.amazon.rabbit.android.dvic.presentation.certifyrepairs.nocertifyissues;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.brics.ViewBuilder;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoCertifyIssuesBuilder.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/nocertifyissues/NoCertifyIssuesBuilder;", "Lcom/amazon/rabbit/brics/ViewBuilder;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/nocertifyissues/NoCertifyIssuesView;", "<init>", "()V", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "getMobileAnalyticsHelper$RabbitDriverToVehicle_Android_release", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "setMobileAnalyticsHelper$RabbitDriverToVehicle_Android_release", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "onCreateView", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/nocertifyissues/NoCertifyIssuesRouter;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class NoCertifyIssuesBuilder implements ViewBuilder<NoCertifyIssuesView> {
    public static final int $stable = 8;

    @Inject
    public MobileAnalyticsHelper mobileAnalyticsHelper;

    public NoCertifyIssuesBuilder() {
        DaggerAndroid.inject(this);
    }

    public NoCertifyIssuesRouter build(TaskListener taskListener) {
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        return new NoCertifyIssuesRouter(new NoCertifyIssuesInteractor(getMobileAnalyticsHelper$RabbitDriverToVehicle_Android_release()), this, taskListener);
    }

    public final MobileAnalyticsHelper getMobileAnalyticsHelper$RabbitDriverToVehicle_Android_release() {
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        if (mobileAnalyticsHelper != null) {
            return mobileAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mobileAnalyticsHelper");
        return null;
    }

    @Override // com.amazon.rabbit.brics.ViewBuilder
    public NoCertifyIssuesView onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NoCertifyIssuesView(context);
    }

    public final void setMobileAnalyticsHelper$RabbitDriverToVehicle_Android_release(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "<set-?>");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }
}
