package com.amazon.rabbitjjandroid.interfaces;

import com.amazon.location.model.Location;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import com.amazon.rabbitjj.reporting.ConnectedDevicesMetricConstants;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: ConnectedDevicesDeliveryMetadataStore.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J \u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H&J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H&J\b\u0010\u0015\u001a\u00020\u0003H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesDeliveryMetadataStore;", "", "putMetadata", "", HandleDeliveryExceptionTask.KEY_TRANSPORT_REQUEST_ID, "", "metadata", "", "putLocation", "location", "Lcom/amazon/location/model/Location;", "putTimestamp", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Lorg/joda/time/DateTime;", "getAndRemoveMetadata", "getAndRemoveLocation", "getAndRemoveTimestamp", "getLocationForAnyTr", QueryValidator.TR_ID_PARAM, "", "getTimestampForAnyTr", "clear", "Companion", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectedDevicesDeliveryMetadataStore {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: ConnectedDevicesDeliveryMetadataStore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesDeliveryMetadataStore$Companion;", "", "<init>", "()V", "SMART_GLASSES_METADATA", "", "", "getSMART_GLASSES_METADATA", "()Ljava/util/Map;", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Map<String, String> SMART_GLASSES_METADATA = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("connected_devices", ConnectedDevicesMetricConstants.SMART_GLASSES));

        private Companion() {
        }

        public final Map<String, String> getSMART_GLASSES_METADATA() {
            return SMART_GLASSES_METADATA;
        }
    }

    void clear();

    Location getAndRemoveLocation(String transportRequestId);

    Map<String, String> getAndRemoveMetadata(String transportRequestId);

    DateTime getAndRemoveTimestamp(String transportRequestId);

    Location getLocationForAnyTr(List<String> transportRequestIds);

    DateTime getTimestampForAnyTr(List<String> transportRequestIds);

    void putLocation(String transportRequestId, Location location);

    void putMetadata(String transportRequestId, Map<String, String> metadata);

    void putTimestamp(String transportRequestId, DateTime timestamp);
}
