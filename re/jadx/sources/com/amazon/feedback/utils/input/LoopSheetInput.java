package com.amazon.feedback.utils.input;

import com.amazon.rabbit.android.communication.iris.models.FeedbackSheet;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LoopInput.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/feedback/utils/input/LoopSheetInput;", "", "generateAccessCodeSheet", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackSheet;", "generateBusinessHoursSheet", "generateBusinessHoursSheetsWithMediaWidgets", "", "mediaReferenceId", "", "generateParentSheet", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LoopSheetInput {
    FeedbackSheet generateAccessCodeSheet();

    FeedbackSheet generateBusinessHoursSheet();

    List<FeedbackSheet> generateBusinessHoursSheetsWithMediaWidgets(String mediaReferenceId);

    FeedbackSheet generateParentSheet();
}
