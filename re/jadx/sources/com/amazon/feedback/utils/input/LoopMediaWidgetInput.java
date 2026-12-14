package com.amazon.feedback.utils.input;

import com.amazon.rabbit.android.communication.iris.models.FeedbackWidget;
import kotlin.Metadata;

/* JADX INFO: compiled from: LoopInput.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/feedback/utils/input/LoopMediaWidgetInput;", "", "generateAttachMediaWidget", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackWidget;", "identifier", "", "generatePreviewMediaWidget", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LoopMediaWidgetInput {
    FeedbackWidget generateAttachMediaWidget(String identifier);

    FeedbackWidget generatePreviewMediaWidget(String identifier);
}
