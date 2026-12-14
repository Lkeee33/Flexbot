package com.amazon.rabbit.android.business.feedback;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.gtsandroid.geotrace.GeotraceDao;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.business.authentication.Authenticator;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.feedback.dao.AppFeedbackDao;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.data.feedback.model.AddressIdentifier;
import com.amazon.rabbit.android.data.feedback.model.Feedback;
import com.amazon.rabbit.android.data.stops.model.Address;
import com.amazon.rabbit.android.data.sync.SntpClient;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.transportation.frat.AppFeedback;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: AppFeedbackOperation.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJd\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0002\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/business/feedback/AppFeedbackOperation;", "Lcom/amazon/rabbit/android/business/feedback/FeedbackOperation;", "context", "Landroid/content/Context;", "geotraceDao", "Lcom/amazon/gtsandroid/geotrace/GeotraceDao;", "mAppFeedbackDao", "Lcom/amazon/rabbit/android/data/feedback/dao/AppFeedbackDao;", "authenticator", "Lcom/amazon/rabbit/android/business/authentication/Authenticator;", "sntpClient", "Lcom/amazon/rabbit/android/data/sync/SntpClient;", "<init>", "(Landroid/content/Context;Lcom/amazon/gtsandroid/geotrace/GeotraceDao;Lcom/amazon/rabbit/android/data/feedback/dao/AppFeedbackDao;Lcom/amazon/rabbit/android/business/authentication/Authenticator;Lcom/amazon/rabbit/android/data/sync/SntpClient;)V", "doStoreFeedback", "", "currentTime", "Lorg/joda/time/DateTime;", "latLng", "Lcom/amazon/location/model/geofence/LatLng;", "altitude", "", FeedbackDaoConstants.COL_FEEDBACK_ID, "", "Lcom/amazon/rabbit/android/business/feedback/FeedbackContext;", "addressIdentifier", "Lcom/amazon/rabbit/android/data/feedback/model/AddressIdentifier;", FeedbackDaoConstants.COL_EMPLOYEE_ID, PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/rabbit/android/data/stops/model/Address;", "referenceId", "scannableId", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppFeedbackOperation extends FeedbackOperation {
    private static final String LOG_TAG;
    private final AppFeedbackDao mAppFeedbackDao;
    public static final int $stable = 8;

    static {
        Intrinsics.checkNotNullExpressionValue("AppFeedbackOperation", "getSimpleName(...)");
        LOG_TAG = "AppFeedbackOperation";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public AppFeedbackOperation(Context context, GeotraceDao geotraceDao, AppFeedbackDao mAppFeedbackDao, Authenticator authenticator, SntpClient sntpClient) {
        super(context, geotraceDao, authenticator, sntpClient);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(geotraceDao, "geotraceDao");
        Intrinsics.checkNotNullParameter(mAppFeedbackDao, "mAppFeedbackDao");
        Intrinsics.checkNotNullParameter(authenticator, "authenticator");
        Intrinsics.checkNotNullParameter(sntpClient, "sntpClient");
        this.mAppFeedbackDao = mAppFeedbackDao;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazon.rabbit.android.business.feedback.FeedbackOperation
    public void doStoreFeedback(DateTime currentTime, LatLng latLng, double altitude, String feedbackId, FeedbackContext context, AddressIdentifier addressIdentifier, String employeeId, Address address, String referenceId, String scannableId) {
        Intrinsics.checkNotNullParameter(currentTime, "currentTime");
        Intrinsics.checkNotNullParameter(feedbackId, "feedbackId");
        Intrinsics.checkNotNullParameter(employeeId, "employeeId");
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (!(context instanceof AppFeedbackContext)) {
            RLog.e(LOG_TAG, "Context does not match operation: ", context != null ? context.getClass().getSimpleName() : null);
        } else {
            AppFeedbackContext appFeedbackContext = (AppFeedbackContext) context;
            this.mAppFeedbackDao.insertFeedback(new Feedback(feedbackId, currentTime, employeeId, latLng, altitude, new AppFeedback.Builder(objArr2 == true ? 1 : 0, 1, objArr == true ? 1 : 0).withAppVersion(appFeedbackContext.mAppVersion).withCategoryType(appFeedbackContext.mCategory).withFeedbackText(appFeedbackContext.mFeedbackText).withDeviceType("").build()));
        }
    }
}
