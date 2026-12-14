package com.amazon.rabbit.android.machinelearning;

import kotlin.Metadata;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\"\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"DEFAULT_INFERENCE_LABEL", "", "DEFAULT_IMAGE_MEAN", "", "DEFAULT_IMAGE_STD", "RGB_NORMALIZATION_STD", "BODHI_MODEL_MEAN", "", "getBODHI_MODEL_MEAN", "()[F", "BODHI_MODEL_STD", "getBODHI_MODEL_STD", "RabbitAndroidMachineLearning_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MachineLearningConstants {
    private static final float[] BODHI_MODEL_MEAN = {0.485f, 0.456f, 0.406f};
    private static final float[] BODHI_MODEL_STD = {0.229f, 0.224f, 0.225f};
    public static final float DEFAULT_IMAGE_MEAN = 0.0f;
    public static final float DEFAULT_IMAGE_STD = 1.0f;
    public static final String DEFAULT_INFERENCE_LABEL = "Unknown Inference Value";
    public static final float RGB_NORMALIZATION_STD = 255.0f;

    public static final float[] getBODHI_MODEL_MEAN() {
        return BODHI_MODEL_MEAN;
    }

    public static final float[] getBODHI_MODEL_STD() {
        return BODHI_MODEL_STD;
    }
}
