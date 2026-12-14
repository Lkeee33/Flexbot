package com.amazon.rabbit.android.presentation.unabletodeliver;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.StopHelper;
import com.amazon.rabbit.android.onroad.R;
import com.amazon.rabbit.android.onroad.core.extras.OnRoadExtras;
import com.amazon.rabbit.android.thirdpartylockers.model.hes.ConfirmReasonCode;
import com.amazon.transportstops.model.TransportVectorReasonCode;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpecialtyWorkflowReasonCodeProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\t\u0012\u00070\b¢\u0006\u0002\b\f0\u0007J\u0014\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/unabletodeliver/SpecialtyWorkflowReasonCodeProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getUtdReasonCodes", "", "", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "getReturnReasonCodes", "Lkotlin/jvm/internal/EnhancedNullability;", OnRoadExtras.DELIVERY, "pickup", "commingled", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SpecialtyWorkflowReasonCodeProvider {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public SpecialtyWorkflowReasonCodeProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final Map<String, String> commingled() {
        return delivery();
    }

    private final Map<String, String> delivery() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(ConfirmReasonCode.LOCKER_ISSUE, this.context.getString(R.string.selectReasonLockerIssue)), TuplesKt.to("INACCESSIBLE", this.context.getString(R.string.selectReasonAccessProblem)), TuplesKt.to(TransportVectorReasonCode.BUSINESS_CLOSED, this.context.getString(R.string.selectReasonBusinessClosed)), TuplesKt.to("ADDRESS_NOT_FOUND", this.context.getString(R.string.selectReasonAddressNotFound)), TuplesKt.to("PICKUP_NOT_READY", this.context.getString(R.string.selectReasonShipmentNotReady)), TuplesKt.to("ACCESS_CODE_ISSUE", this.context.getString(R.string.selectReasonAccessCodeIssue)), TuplesKt.to(TransportVectorReasonCode.MERCHANT_UNAVAILABLE, this.context.getString(R.string.selectReasonMerchantUnavailable)), TuplesKt.to(TransportVectorReasonCode.NO_SECURE_LOCATION, this.context.getString(R.string.selectReasonNoSecureLocation)), TuplesKt.to("BAD_WEATHER", this.context.getString(R.string.selectReasonBadWeather)), TuplesKt.to("TOO_LATE", this.context.getString(R.string.selectReasonTooLate)));
    }

    private final Map<String, String> pickup() {
        return MapsKt__MapsKt.plus(delivery(), MapsKt__MapsKt.mapOf(TuplesKt.to("IMPROPERLY_PACKAGED", this.context.getString(com.amazon.rabbit.android.itinerary.models.R.string.reason_improperly_packaged)), TuplesKt.to("OUT_OF_LABELS", this.context.getString(com.amazon.rabbit.android.itinerary.models.R.string.reason_out_of_labels)), TuplesKt.to("PICKUP_DECLINED", this.context.getString(com.amazon.rabbit.android.itinerary.models.R.string.reason_pickup_declined)), TuplesKt.to(TransportVectorReasonCode.CUSTOMER_UNAVAILABLE, this.context.getString(com.amazon.rabbit.android.itinerary.models.R.string.reason_customer_unavailable))));
    }

    public final Map<String, String> getReturnReasonCodes() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("MISSING", this.context.getString(R.string.returnItemsMissingTitle)), TuplesKt.to(TransportVectorReasonCode.DAMAGED, this.context.getString(R.string.returnItemsDamagedTitle)), TuplesKt.to("PICKUP_NOT_READY", this.context.getString(R.string.selectReasonShipmentNotReady)), TuplesKt.to("NOT_WANTED", this.context.getString(R.string.returnItemsNotWantedTitle)));
    }

    public final Map<String, String> getUtdReasonCodes(Stop stop) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        return StopHelper.isPickup(stop) ? pickup() : commingled();
    }
}
