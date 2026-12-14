package com.amplifyframework.predictions.aws.adapter;

import aws.sdk.kotlin.services.rekognition.model.EmotionName;
import com.amplifyframework.predictions.models.EmotionType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmotionTypeAdapter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/predictions/aws/adapter/EmotionTypeAdapter;", "", "<init>", "()V", "fromRekognition", "Lcom/amplifyframework/predictions/models/EmotionType;", "emotion", "", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EmotionTypeAdapter {
    public static final EmotionTypeAdapter INSTANCE = new EmotionTypeAdapter();

    private EmotionTypeAdapter() {
    }

    @JvmStatic
    public static final EmotionType fromRekognition(String emotion) {
        Intrinsics.checkNotNullParameter(emotion, "emotion");
        EmotionName.INSTANCE.getClass();
        EmotionName emotionNameFromValue = EmotionName.Companion.fromValue(emotion);
        if (Intrinsics.areEqual(emotionNameFromValue, EmotionName.Happy.INSTANCE)) {
            return EmotionType.HAPPY;
        }
        if (Intrinsics.areEqual(emotionNameFromValue, EmotionName.Sad.INSTANCE)) {
            return EmotionType.SAD;
        }
        if (Intrinsics.areEqual(emotionNameFromValue, EmotionName.Angry.INSTANCE)) {
            return EmotionType.ANGRY;
        }
        if (Intrinsics.areEqual(emotionNameFromValue, EmotionName.Confused.INSTANCE)) {
            return EmotionType.CONFUSED;
        }
        if (Intrinsics.areEqual(emotionNameFromValue, EmotionName.Disgusted.INSTANCE)) {
            return EmotionType.DISGUSTED;
        }
        if (Intrinsics.areEqual(emotionNameFromValue, EmotionName.Surprised.INSTANCE)) {
            return EmotionType.SURPRISED;
        }
        if (Intrinsics.areEqual(emotionNameFromValue, EmotionName.Calm.INSTANCE)) {
            return EmotionType.CALM;
        }
        return Intrinsics.areEqual(emotionNameFromValue, EmotionName.Fear.INSTANCE) ? EmotionType.FEAR : EmotionType.UNKNOWN;
    }
}
