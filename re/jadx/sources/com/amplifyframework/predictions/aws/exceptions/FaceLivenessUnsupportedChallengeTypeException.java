package com.amplifyframework.predictions.aws.exceptions;

import com.amplifyframework.annotations.InternalAmplifyApi;
import com.amplifyframework.predictions.PredictionsException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceLivenessUnsupportedChallengeTypeException.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amplifyframework/predictions/aws/exceptions/FaceLivenessUnsupportedChallengeTypeException;", "Lcom/amplifyframework/predictions/PredictionsException;", "message", "", "cause", "", "recoverySuggestion", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final class FaceLivenessUnsupportedChallengeTypeException extends PredictionsException {
    public FaceLivenessUnsupportedChallengeTypeException() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceLivenessUnsupportedChallengeTypeException(String message, Throwable th, String recoverySuggestion) {
        super(message, th, recoverySuggestion);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
    }

    public /* synthetic */ FaceLivenessUnsupportedChallengeTypeException(String str, Throwable th, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "Received an unsupported ChallengeType from the backend." : str, (i2 & 2) != 0 ? null : th, (i2 & 4) != 0 ? "Verify that the Challenges configured in your backend are supported by the frontend code (e.g. Amplify UI)" : str2);
    }
}
