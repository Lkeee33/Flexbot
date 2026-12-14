package com.amazon.rabbit.android.onroad.data.consolidateupdates;

import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.brics.Router;
import com.amazon.rabbit.platform.tasks.FunctionalBuilder;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConsolidateFulfillmentUpdatesBuilder.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/consolidateupdates/ConsolidateFulfillmentUpdatesBuilder;", "Lcom/amazon/rabbit/platform/tasks/FunctionalBuilder;", "Lcom/amazon/rabbit/android/onroad/data/consolidateupdates/ConsolidateFulfillmentUpdatesContract;", "<init>", "()V", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "getMobileAnalyticsHelper", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "setMobileAnalyticsHelper", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/brics/Router;", "contract", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConsolidateFulfillmentUpdatesBuilder implements FunctionalBuilder<ConsolidateFulfillmentUpdatesContract> {

    @Inject
    public MobileAnalyticsHelper mobileAnalyticsHelper;

    @Override // com.amazon.rabbit.platform.tasks.FunctionalBuilder
    public Router<?> build(ConsolidateFulfillmentUpdatesContract contract, TaskListener taskListener) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        DaggerAndroid.inject(this);
        ConsolidateFulfillmentUpdatesInteractor consolidateFulfillmentUpdatesInteractor = new ConsolidateFulfillmentUpdatesInteractor(contract, getMobileAnalyticsHelper());
        ConsolidateFulfillmentUpdatesRouter consolidateFulfillmentUpdatesRouter = new ConsolidateFulfillmentUpdatesRouter(consolidateFulfillmentUpdatesInteractor, taskListener);
        consolidateFulfillmentUpdatesInteractor.setListener(consolidateFulfillmentUpdatesRouter);
        return consolidateFulfillmentUpdatesRouter;
    }

    public final MobileAnalyticsHelper getMobileAnalyticsHelper() {
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        if (mobileAnalyticsHelper != null) {
            return mobileAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mobileAnalyticsHelper");
        return null;
    }

    public final void setMobileAnalyticsHelper(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "<set-?>");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }
}
