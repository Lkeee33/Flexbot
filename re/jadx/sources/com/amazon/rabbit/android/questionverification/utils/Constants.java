package com.amazon.rabbit.android.questionverification.utils;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.room.InvalidationTracker$Companion$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/utils/Constants;", "", "<init>", "()V", "EMPTY_STRING", "", "PARSING_FAILURE_NODE_ID", "VERIFICATION_PREFIX", "VERIFIED_MARK", "generateVerifiedPackageKey", "stopId", "scannableId", "generateVerifiedQuestionKey", "generateVerifiedTargetKey", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Constants {
    public static final String EMPTY_STRING = "";
    public static final Constants INSTANCE = new Constants();
    public static final String PARSING_FAILURE_NODE_ID = "rabbit_question_verification_parsing_failure_node_id";
    private static final String VERIFICATION_PREFIX = "verification";
    public static final String VERIFIED_MARK = "verified";

    private Constants() {
    }

    public final String generateVerifiedPackageKey(String stopId, String scannableId) {
        return MetricSchema$$ExternalSyntheticOutline1.m(InvalidationTracker$Companion$$ExternalSyntheticOutline0.m(stopId, "stopId", scannableId, "scannableId", "verification-"), stopId, "-", scannableId);
    }

    public final String generateVerifiedQuestionKey(String stopId, String scannableId) {
        return C0742g$$ExternalSyntheticOutline0.m(InvalidationTracker$Companion$$ExternalSyntheticOutline0.m(stopId, "stopId", scannableId, "scannableId", "verification-"), stopId, "-", scannableId, "-questions");
    }

    public final String generateVerifiedTargetKey(String stopId, String scannableId) {
        return C0742g$$ExternalSyntheticOutline0.m(InvalidationTracker$Companion$$ExternalSyntheticOutline0.m(stopId, "stopId", scannableId, "scannableId", "verification-"), stopId, "-", scannableId, "-targets");
    }
}
