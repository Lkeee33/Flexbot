package com.amazon.rabbit.android.business.feedback;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.gtsandroid.geotrace.GeotraceDao;
import com.amazon.location.model.Distance;
import com.amazon.location.model.Location;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.business.authentication.Authenticator;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.data.feedback.model.AddressIdentifier;
import com.amazon.rabbit.android.data.stops.model.Address;
import com.amazon.rabbit.android.data.sync.SntpClient;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.switchyard.sdk.core.device.identification.AppInstanceIdentificationProvider;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: FeedbackOperation.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\b'\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ8\u0010\f\u001a\u00020\r2\b\u0010\u0002\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014Jd\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\b\u0010\u0002\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/business/feedback/FeedbackOperation;", "", "context", "Landroid/content/Context;", "geotraceDao", "Lcom/amazon/gtsandroid/geotrace/GeotraceDao;", "authenticator", "Lcom/amazon/rabbit/android/business/authentication/Authenticator;", "sntpClient", "Lcom/amazon/rabbit/android/data/sync/SntpClient;", "<init>", "(Landroid/content/Context;Lcom/amazon/gtsandroid/geotrace/GeotraceDao;Lcom/amazon/rabbit/android/business/authentication/Authenticator;Lcom/amazon/rabbit/android/data/sync/SntpClient;)V", "storeFeedback", "", "Lcom/amazon/rabbit/android/business/feedback/FeedbackContext;", "addressIdentifier", "Lcom/amazon/rabbit/android/data/feedback/model/AddressIdentifier;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/rabbit/android/data/stops/model/Address;", "referenceId", "", "scannableId", "doStoreFeedback", "currentTime", "Lorg/joda/time/DateTime;", "latLng", "Lcom/amazon/location/model/geofence/LatLng;", "altitude", "", FeedbackDaoConstants.COL_FEEDBACK_ID, FeedbackDaoConstants.COL_EMPLOYEE_ID, "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FeedbackOperation {
    private static final String TAG;
    private final Authenticator authenticator;
    private final Context context;
    private final GeotraceDao geotraceDao;
    private final SntpClient sntpClient;
    public static final int $stable = 8;

    static {
        Intrinsics.checkNotNullExpressionValue("FeedbackOperation", "getSimpleName(...)");
        TAG = "FeedbackOperation";
    }

    public FeedbackOperation(Context context, GeotraceDao geotraceDao, Authenticator authenticator, SntpClient sntpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(geotraceDao, "geotraceDao");
        Intrinsics.checkNotNullParameter(authenticator, "authenticator");
        Intrinsics.checkNotNullParameter(sntpClient, "sntpClient");
        this.context = context;
        this.geotraceDao = geotraceDao;
        this.authenticator = authenticator;
        this.sntpClient = sntpClient;
    }

    public abstract void doStoreFeedback(DateTime currentTime, LatLng latLng, double altitude, String feedbackId, FeedbackContext context, AddressIdentifier addressIdentifier, String employeeId, Address address, String referenceId, String scannableId);

    public final void storeFeedback(FeedbackContext context, AddressIdentifier addressIdentifier, Address address, String referenceId, String scannableId) {
        LatLng latLng;
        DateTime dateTimeNow = this.sntpClient.now();
        Location lastKnownLocation = this.geotraceDao.getLastKnownLocation(this.authenticator.getDirectedId());
        double distanceInMeters = 0.0d;
        if (lastKnownLocation != null) {
            latLng = new LatLng(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude());
            Distance altitude = lastKnownLocation.getAltitude();
            if (altitude != null) {
                distanceInMeters = altitude.getDistanceInMeters();
            }
        } else {
            latLng = null;
        }
        LatLng latLng2 = latLng;
        String str = this.authenticator.getDirectedId() + "_" + AppInstanceIdentificationProvider.getAppInstanceId(this.context.getApplicationContext()) + "_" + UUID.randomUUID();
        RLog.i(TAG, "Feedback submitted with id: " + str);
        Intrinsics.checkNotNull(dateTimeNow);
        String directedId = this.authenticator.getDirectedId();
        Intrinsics.checkNotNullExpressionValue(directedId, "getDirectedId(...)");
        doStoreFeedback(dateTimeNow, latLng2, distanceInMeters, str, context, addressIdentifier, directedId, address, referenceId, scannableId);
    }
}
