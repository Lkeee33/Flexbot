package com.amazon.rabbit.android.keyforbusiness.feedback.statemachine;

import android.content.Context;
import com.amazon.rabbit.android.communication.iris.models.FeedbackOption;
import com.amazon.rabbit.android.keyforbusiness.feedback.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessFeedbackStateMachineInputBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/feedback/statemachine/SecureAccessFeedbackOption;", "", "identifier", "", "textResourceId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getIdentifier", "()Ljava/lang/String;", "getTextResourceId", "()I", "ACCESS_POINT_PHOTO_INCORRECT", "ACCESS_POINT_UNLOCK_FAILED", "ACCESS_POINT_NOT_FOUND", "MULTIPLE_RESTRICTED_ACCESS", "TROUBLE_EXITING", "toIrisFeedbackOption", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackOption;", "context", "Landroid/content/Context;", "RabbitSecureAccessFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
enum SecureAccessFeedbackOption {
    ACCESS_POINT_PHOTO_INCORRECT("ap_photo_incorrect", R.string.secure_access_feedback_answer_point_photo_is_incorrect),
    ACCESS_POINT_UNLOCK_FAILED("ap_unlock_failed", R.string.secure_access_feedback_answer_access_point_does_not_unlock),
    ACCESS_POINT_NOT_FOUND("ap_not_found", R.string.secure_access_feedback_answer_cannot_locate_access_point),
    MULTIPLE_RESTRICTED_ACCESS("multiple_restricted_access", R.string.secure_access_feedback_answer_not_all_access_points_have_1_click_access),
    TROUBLE_EXITING("trouble_exiting", R.string.secure_access_feedback_answer_trouble_exiting);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String identifier;
    private final int textResourceId;

    SecureAccessFeedbackOption(String str, int i2) {
        this.identifier = str;
        this.textResourceId = i2;
    }

    public static EnumEntries<SecureAccessFeedbackOption> getEntries() {
        return $ENTRIES;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final int getTextResourceId() {
        return this.textResourceId;
    }

    public final FeedbackOption toIrisFeedbackOption(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.identifier;
        String string = context.getString(this.textResourceId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new FeedbackOption(str, string, null, null, null, 28, null);
    }
}
