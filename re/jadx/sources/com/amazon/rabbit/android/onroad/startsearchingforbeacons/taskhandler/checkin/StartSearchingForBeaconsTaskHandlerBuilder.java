package com.amazon.rabbit.android.onroad.startsearchingforbeacons.taskhandler.checkin;

import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.brics.Router;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazon.rabbit.platform.tasks.TaskBuilder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.gson.JsonElement;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: compiled from: StartSearchingForBeaconsTaskHandlerBuilder.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/onroad/startsearchingforbeacons/taskhandler/checkin/StartSearchingForBeaconsTaskHandlerBuilder;", "Lcom/amazon/rabbit/platform/tasks/TaskBuilder;", "<init>", "()V", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "getMobileAnalyticsHelper", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "setMobileAnalyticsHelper", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/brics/Router;", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", "cancellable", "Lkotlinx/coroutines/CancellableContinuation;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StartSearchingForBeaconsTaskHandlerBuilder implements TaskBuilder {

    @Inject
    public MobileAnalyticsHelper mobileAnalyticsHelper;

    @Override // com.amazon.rabbit.platform.tasks.TaskBuilder
    public Router<?> build(JsonElement input, CancellableContinuation<? super JsonElement> cancellable) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(cancellable, "cancellable");
        DaggerAndroid.inject(this);
        StartSearchingForBeaconsTaskHandlerInteractor startSearchingForBeaconsTaskHandlerInteractor = new StartSearchingForBeaconsTaskHandlerInteractor(input, cancellable, getMobileAnalyticsHelper());
        StartSearchingForBeaconsTaskHandlerRouter startSearchingForBeaconsTaskHandlerRouter = new StartSearchingForBeaconsTaskHandlerRouter(startSearchingForBeaconsTaskHandlerInteractor);
        startSearchingForBeaconsTaskHandlerInteractor.setListener$RabbitAndroidOnRoad_release(startSearchingForBeaconsTaskHandlerRouter);
        return startSearchingForBeaconsTaskHandlerRouter;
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
