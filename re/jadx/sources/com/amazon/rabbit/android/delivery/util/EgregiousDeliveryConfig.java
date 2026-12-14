package com.amazon.rabbit.android.delivery.util;

import android.content.Context;
import com.amazon.rabbit.android.instacheck.R;
import com.amazon.rabbit.android.instacheck.bric.reasonselect.PhotoFeedbackOverrideOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EgregiousDeliveryConfig.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/delivery/util/EgregiousDeliveryConfig;", "", "<init>", "()V", "ACCEPTABLE_BACKUP_REASON_CODE", "", "SUGGESTED_LOCATION_REASON_CODE", "CUSTOMER_REQUEST_OTHER_REASON_CODE", "SAFETY_ISSUE_REASON_CODE", "getPhotoFeedbackOverrideOptions", "", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/PhotoFeedbackOverrideOption;", "context", "Landroid/content/Context;", "getPhotoFeedbackOverrideQuestionText", "getPhotoFeedbackOverrideContinueButtonText", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EgregiousDeliveryConfig {
    private static final String ACCEPTABLE_BACKUP_REASON_CODE = "EgregiousDelivery.reportIssue.acceptableBackup";
    private static final String CUSTOMER_REQUEST_OTHER_REASON_CODE = "EgregiousDelivery.reportIssue.customerRequestedOther";
    public static final EgregiousDeliveryConfig INSTANCE = new EgregiousDeliveryConfig();
    private static final String SAFETY_ISSUE_REASON_CODE = "EgregiousDelivery.reportIssue.safetyIssue";
    private static final String SUGGESTED_LOCATION_REASON_CODE = "EgregiousDelivery.reportIssue.suggestedLocation";

    private EgregiousDeliveryConfig() {
    }

    public final String getPhotoFeedbackOverrideContinueButtonText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.detect_egregious_reason_question_primary_button_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final List<PhotoFeedbackOverrideOption> getPhotoFeedbackOverrideOptions(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.detect_egregious_reason_option_acceptable_backup);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PhotoFeedbackOverrideOption photoFeedbackOverrideOption = new PhotoFeedbackOverrideOption(ACCEPTABLE_BACKUP_REASON_CODE, string);
        String string2 = context.getString(R.string.detect_egregious_reason_option_suggested_location);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        PhotoFeedbackOverrideOption photoFeedbackOverrideOption2 = new PhotoFeedbackOverrideOption(SUGGESTED_LOCATION_REASON_CODE, string2);
        String string3 = context.getString(R.string.detect_egregious_reason_option_customer_request_other);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        PhotoFeedbackOverrideOption photoFeedbackOverrideOption3 = new PhotoFeedbackOverrideOption(CUSTOMER_REQUEST_OTHER_REASON_CODE, string3);
        String string4 = context.getString(R.string.detect_egregious_reason_option_safety_issue);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new PhotoFeedbackOverrideOption[]{photoFeedbackOverrideOption, photoFeedbackOverrideOption2, photoFeedbackOverrideOption3, new PhotoFeedbackOverrideOption(SAFETY_ISSUE_REASON_CODE, string4)});
    }

    public final String getPhotoFeedbackOverrideQuestionText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.detect_egregious_reason_question_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
