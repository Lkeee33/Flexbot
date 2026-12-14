package com.amazon.maps.engagement.model;

import android.location.Location;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: FeedbackMetricRecorder.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&Jh\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J$\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0018\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u001a\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H&Jr\u0010\u001b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H&J \u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H&¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/engagement/model/FeedbackMetricRecorder;", "", "userInitiatedFeedback", "", "source", "", "userSubmittedFeedback", FeedbackDaoConstants.COL_FEEDBACK_ID, FeedbackDaoConstants.COL_FEEDBACK_TYPE, "location", "Landroid/location/Location;", MadsConstants.DURATION_MS, "", "mediaAttached", "addressId", "requestId", "routeId", BaseTexMexInfoProvider.SUB_ROUTE_ID, "userCancelledFeedback", "lastSheetId", "userDeletedFeedbackMedia", "userFinishedMediaAnnotation", "value", "userAbandonedMediaAnnotation", "userSelectedLocationOption", "uniqueIdentifier", "userSelectedSubstop", "userSubmittedGroupStopFeedback", "substopInfo", "imageUploadFailed", "mediaReferenceId", "imageId", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeedbackMetricRecorder {
    void imageUploadFailed(String feedbackId, String mediaReferenceId, String imageId);

    void userAbandonedMediaAnnotation(int durationMs, String value);

    void userCancelledFeedback(int durationMs, String lastSheetId, String source);

    void userDeletedFeedbackMedia(String source);

    void userFinishedMediaAnnotation(int durationMs, String value);

    void userInitiatedFeedback(String source);

    void userSelectedLocationOption(String value, String uniqueIdentifier);

    void userSelectedSubstop(String value, String uniqueIdentifier);

    void userSubmittedFeedback(String feedbackId, String feedbackType, Location location, int durationMs, int mediaAttached, String addressId, String requestId, String routeId, String subRouteId, String source);

    void userSubmittedGroupStopFeedback(String feedbackId, String feedbackType, Location location, int durationMs, int mediaAttached, String addressId, String requestId, String routeId, String subRouteId, String source, String substopInfo);
}
