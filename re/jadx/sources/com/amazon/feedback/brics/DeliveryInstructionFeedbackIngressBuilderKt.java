package com.amazon.feedback.brics;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryInstructionFeedbackIngressBuilder.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"shouldUseGeoStudioPresentation", "", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DeliveryInstructionFeedbackIngressBuilderKt {
    public static final boolean shouldUseGeoStudioPresentation(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "<this>");
        return weblabManager.isTreatment(Weblab.RABBIT_ANDROID_GEOSTUDIO_WIDGETS, "T1", "T2");
    }
}
