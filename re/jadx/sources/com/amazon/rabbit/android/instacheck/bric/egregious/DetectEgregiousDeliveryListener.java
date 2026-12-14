package com.amazon.rabbit.android.instacheck.bric.egregious;

import com.amazon.rabbit.android.machinelearning.ModelInferenceStatus;
import kotlin.Metadata;

/* JADX INFO: compiled from: DetectEgregiousDeliveryBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0014\u0010\u0007\u001a\u00020\u00032\n\u0010\b\u001a\u00060\tj\u0002`\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH&J\"\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/egregious/DetectEgregiousDeliveryListener;", "", "onModelUnavailable", "", "onImagePreparationComplete", "processingTime", "", "onImagePreparationError", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onModelInferenceComplete", "confidenceValue", "", "onModelInferenceError", "status", "Lcom/amazon/rabbit/android/machinelearning/ModelInferenceStatus;", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DetectEgregiousDeliveryListener {

    /* JADX INFO: compiled from: DetectEgregiousDeliveryBuilder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void onModelInferenceError$default(DetectEgregiousDeliveryListener detectEgregiousDeliveryListener, ModelInferenceStatus modelInferenceStatus, Exception exc, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onModelInferenceError");
        }
        if ((i2 & 2) != 0) {
            exc = null;
        }
        detectEgregiousDeliveryListener.onModelInferenceError(modelInferenceStatus, exc);
    }

    void onImagePreparationComplete(long processingTime);

    void onImagePreparationError(Exception exception);

    void onModelInferenceComplete(long processingTime, double confidenceValue);

    void onModelInferenceError(ModelInferenceStatus status, Exception exception);

    void onModelUnavailable();
}
