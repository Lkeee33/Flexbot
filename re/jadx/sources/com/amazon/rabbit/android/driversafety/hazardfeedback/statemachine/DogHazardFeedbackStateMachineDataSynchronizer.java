package com.amazon.rabbit.android.driversafety.hazardfeedback.statemachine;

import android.content.Context;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.platform.data.DataSyncSource;
import com.amazon.rabbit.platform.data.StateMachineDataSource;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DogHazardFeedbackStateMachineDataSource.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010(\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/driversafety/hazardfeedback/statemachine/DogHazardFeedbackStateMachineDataSynchronizer;", "Lcom/amazon/rabbit/platform/data/DataSyncSource;", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getSyncData", "", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DogHazardFeedbackStateMachineDataSynchronizer implements DataSyncSource<StateMachineDataSource> {

    @Inject
    public Context context;

    public DogHazardFeedbackStateMachineDataSynchronizer() {
        DaggerAndroid.inject(this);
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    @Override // com.amazon.rabbit.platform.data.DataSyncSource
    public Iterator<StateMachineDataSource> getSyncData() {
        return new DogHazardFeedbackStateMachineDataSource(getContext()).getSyncData$RabbitHazardFeedback_Android_release();
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }
}
