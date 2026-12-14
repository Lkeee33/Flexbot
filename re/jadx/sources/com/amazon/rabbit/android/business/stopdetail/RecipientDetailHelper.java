package com.amazon.rabbit.android.business.stopdetail;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.ptrs.model.trlocation.Address;
import com.amazon.rabbit.android.data.ptrs.model.trlocation.TrLocation;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.lasthundredyards.models.legacy.StopDetailType;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecipientDetailHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/business/stopdetail/RecipientDetailHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getRecipientName", "", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "stopDetailType", "Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/StopDetailType;", "trs", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RecipientDetailHelper {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public RecipientDetailHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final String getRecipientName(Stop stop, StopDetailType stopDetailType, List<TransportRequest> trs) {
        TrLocation destinationAddress;
        Address address;
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(stopDetailType, "stopDetailType");
        Intrinsics.checkNotNullParameter(trs, "trs");
        TransportRequest transportRequest = (TransportRequest) CollectionsKt___CollectionsKt.firstOrNull((List) trs);
        return (stopDetailType.getClassification() != StopDetailType.Classification.PICKUP || stop.getSubstops().size() <= 1) ? (transportRequest == null || (destinationAddress = transportRequest.getDestinationAddress()) == null || (address = destinationAddress.address) == null) ? null : address.name : this.context.getString(R.string.stop_detail_recipient_multiple);
    }
}
