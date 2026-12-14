package com.amazon.rabbit.android.business.gating;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.data.featuregating.SingleFeatureGate;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: QuestionVerificationGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/QuestionVerificationFeature;", "", "<init>", "()V", "PhotoCapturing", "SecureImageHandling", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class QuestionVerificationFeature {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: QuestionVerificationGate.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/QuestionVerificationFeature$PhotoCapturing;", "Lcom/amazon/rabbit/android/data/featuregating/SingleFeatureGate;", "<init>", "()V", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PhotoCapturing extends SingleFeatureGate {
        public static final PhotoCapturing INSTANCE = new PhotoCapturing();
        public static final int $stable = 8;

        private PhotoCapturing() {
            super(RemoteFeature.ENABLE_QUESTION_PHOTO_VERIFICATION, Weblab.QUESTION_PHOTO_VERIFICATION, null, null, 12, null);
        }
    }

    /* JADX INFO: compiled from: QuestionVerificationGate.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/QuestionVerificationFeature$SecureImageHandling;", "Lcom/amazon/rabbit/android/data/featuregating/SingleFeatureGate;", "<init>", "()V", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SecureImageHandling extends SingleFeatureGate {
        public static final SecureImageHandling INSTANCE = new SecureImageHandling();
        public static final int $stable = 8;

        private SecureImageHandling() {
            super(RemoteFeature.RVP_CUSTOMER_ITEM_IMAGE_SECURE_HANDLING_EXPERIENCE, Weblab.RVP_CUSTOMER_ITEM_IMAGE_SECURE_HANDLING_EXPERIENCE, null, null, 12, null);
        }
    }

    private QuestionVerificationFeature() {
    }

    public /* synthetic */ QuestionVerificationFeature(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
