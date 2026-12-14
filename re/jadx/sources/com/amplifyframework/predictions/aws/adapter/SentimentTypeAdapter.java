package com.amplifyframework.predictions.aws.adapter;

import com.amplifyframework.predictions.models.SentimentType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentimentTypeAdapter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/predictions/aws/adapter/SentimentTypeAdapter;", "", "<init>", "()V", "fromComprehend", "Lcom/amplifyframework/predictions/models/SentimentType;", "sentiment", "", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SentimentTypeAdapter {
    public static final SentimentTypeAdapter INSTANCE = new SentimentTypeAdapter();

    private SentimentTypeAdapter() {
    }

    @JvmStatic
    public static final SentimentType fromComprehend(String sentiment) {
        Intrinsics.checkNotNullParameter(sentiment, "sentiment");
        aws.sdk.kotlin.services.comprehend.model.SentimentType.INSTANCE.getClass();
        aws.sdk.kotlin.services.comprehend.model.SentimentType sentimentTypeFromValue = aws.sdk.kotlin.services.comprehend.model.SentimentType.Companion.fromValue(sentiment);
        if (Intrinsics.areEqual(sentimentTypeFromValue, aws.sdk.kotlin.services.comprehend.model.SentimentType.Positive.INSTANCE)) {
            return SentimentType.POSITIVE;
        }
        if (Intrinsics.areEqual(sentimentTypeFromValue, aws.sdk.kotlin.services.comprehend.model.SentimentType.Negative.INSTANCE)) {
            return SentimentType.NEGATIVE;
        }
        if (Intrinsics.areEqual(sentimentTypeFromValue, aws.sdk.kotlin.services.comprehend.model.SentimentType.Neutral.INSTANCE)) {
            return SentimentType.NEUTRAL;
        }
        return Intrinsics.areEqual(sentimentTypeFromValue, aws.sdk.kotlin.services.comprehend.model.SentimentType.Mixed.INSTANCE) ? SentimentType.MIXED : SentimentType.UNKNOWN;
    }
}
