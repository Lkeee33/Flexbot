package com.amazon.rabbit.android.instacheck.bric.imageprocessing;

import com.amazon.rabbit.android.instacheck.InstaCheckEgregiousResult;
import com.amazon.rabbit.android.instacheck.datamodels.PhotoFeedback;
import com.amazon.rabbit.android.machinelearning.ModelInference;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DetectEgregiousImageProcessingRouter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&Jm\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H&¢\u0006\u0002\u0010\u0016J+\u0010\u0017\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/imageprocessing/DetectEgregiousImageProcessingListener;", "", "onImagePreparationError", "", "modelVersion", "", "onModelInferenceComplete", "modelResult", "Lcom/amazon/rabbit/android/instacheck/InstaCheckEgregiousResult;", "processingTime", "", "confidenceValue", "", "prepareImageDuration", "photoFeedback", "Lcom/amazon/rabbit/android/instacheck/datamodels/PhotoFeedback;", "allowBypassPhotoFeedback", "", "modelType", "modelPredictions", "", "Lcom/amazon/rabbit/android/machinelearning/ModelInference;", "(Lcom/amazon/rabbit/android/instacheck/InstaCheckEgregiousResult;JDLjava/lang/Long;Ljava/lang/String;Lcom/amazon/rabbit/android/instacheck/datamodels/PhotoFeedback;ZLjava/lang/String;Ljava/util/List;)V", "onModelInferenceError", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DetectEgregiousImageProcessingListener {

    /* JADX INFO: compiled from: DetectEgregiousImageProcessingRouter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void onModelInferenceComplete$default(DetectEgregiousImageProcessingListener detectEgregiousImageProcessingListener, InstaCheckEgregiousResult instaCheckEgregiousResult, long j2, double d2, Long l2, String str, PhotoFeedback photoFeedback, boolean z2, String str2, List list, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onModelInferenceComplete");
        }
        if ((i2 & 32) != 0) {
            photoFeedback = null;
        }
        if ((i2 & 64) != 0) {
            z2 = true;
        }
        if ((i2 & 128) != 0) {
            str2 = "";
        }
        if ((i2 & 256) != 0) {
            list = null;
        }
        detectEgregiousImageProcessingListener.onModelInferenceComplete(instaCheckEgregiousResult, j2, d2, l2, str, photoFeedback, z2, str2, list);
    }

    void onImagePreparationError(String modelVersion);

    void onModelInferenceComplete(InstaCheckEgregiousResult modelResult, long processingTime, double confidenceValue, Long prepareImageDuration, String modelVersion, PhotoFeedback photoFeedback, boolean allowBypassPhotoFeedback, String modelType, List<ModelInference> modelPredictions);

    void onModelInferenceError(Long prepareImageDuration, Long processingTime, String modelVersion);
}
