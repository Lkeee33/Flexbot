package com.amplifyframework.predictions.aws.adapter;

import com.amplifyframework.predictions.models.LandmarkType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LandmarkTypeAdapter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/predictions/aws/adapter/LandmarkTypeAdapter;", "", "<init>", "()V", "fromRekognition", "Lcom/amplifyframework/predictions/models/LandmarkType;", "landmark", "", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LandmarkTypeAdapter {
    public static final LandmarkTypeAdapter INSTANCE = new LandmarkTypeAdapter();

    private LandmarkTypeAdapter() {
    }

    @JvmStatic
    public static final LandmarkType fromRekognition(String landmark) {
        Intrinsics.checkNotNullParameter(landmark, "landmark");
        aws.sdk.kotlin.services.rekognition.model.LandmarkType.INSTANCE.getClass();
        aws.sdk.kotlin.services.rekognition.model.LandmarkType landmarkTypeFromValue = aws.sdk.kotlin.services.rekognition.model.LandmarkType.Companion.fromValue(landmark);
        if (Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.EyeLeft.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.LeftEyeLeft.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.LeftEyeRight.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.LeftEyeUp.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.LeftEyeDown.INSTANCE)) {
            return LandmarkType.LEFT_EYE;
        }
        if (Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.EyeRight.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.RightEyeLeft.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.RightEyeRight.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.RightEyeUp.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.RightEyeDown.INSTANCE)) {
            return LandmarkType.RIGHT_EYE;
        }
        if (Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.LeftEyeBrowLeft.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.LeftEyeBrowRight.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.LeftEyeBrowUp.INSTANCE)) {
            return LandmarkType.LEFT_EYEBROW;
        }
        if (Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.RightEyeBrowLeft.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.RightEyeBrowRight.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.RightEyeBrowUp.INSTANCE)) {
            return LandmarkType.RIGHT_EYEBROW;
        }
        if (Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.Nose.INSTANCE)) {
            return LandmarkType.NOSE;
        }
        if (Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.NoseLeft.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.NoseRight.INSTANCE)) {
            return LandmarkType.NOSE_CREST;
        }
        if (Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.MouthLeft.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.MouthRight.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.MouthUp.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.MouthDown.INSTANCE)) {
            return LandmarkType.OUTER_LIPS;
        }
        if (Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.LeftPupil.INSTANCE)) {
            return LandmarkType.LEFT_PUPIL;
        }
        if (Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.RightPupil.INSTANCE)) {
            return LandmarkType.RIGHT_PUPIL;
        }
        return (Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.UpperJawlineLeft.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.MidJawlineLeft.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.ChinBottom.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.MidJawlineRight.INSTANCE) || Intrinsics.areEqual(landmarkTypeFromValue, aws.sdk.kotlin.services.rekognition.model.LandmarkType.UpperJawlineRight.INSTANCE)) ? LandmarkType.FACE_CONTOUR : LandmarkType.UNKNOWN;
    }
}
