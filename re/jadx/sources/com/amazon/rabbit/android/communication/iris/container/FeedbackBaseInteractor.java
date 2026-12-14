package com.amazon.rabbit.android.communication.iris.container;

import com.amazon.rabbit.android.communication.iris.models.FeedbackEventData;
import com.amazon.rabbit.brics.Interactor;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: FeedbackBaseInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\b\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/container/FeedbackBaseInteractor;", "Lcom/amazon/rabbit/brics/Interactor;", "<init>", "()V", "isFulfilled", "", "selectedOptions", "", "", "isOptional", "postProcess", "", "event", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackEventData;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FeedbackBaseInteractor extends Interactor {
    public abstract boolean isFulfilled(List<String> selectedOptions);

    public abstract boolean isOptional();

    public abstract void postProcess(FeedbackEventData event);
}
