package com.amazon.rabbit.android.onroad.core.packages;

import com.amazon.lastmile.itinerary.models.ExceptionOption;
import com.amazon.lastmile.itinerary.models.Fulfillment;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.lasthundredyards.models.ParcelState;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParcelStateHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016R\u001c\u0010\t\u001a\u00020\n*\u00060\u0007j\u0002`\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\f\u001a\u00020\n*\u00060\u0007j\u0002`\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u001c\u0010\r\u001a\u00020\n*\u00060\u0007j\u0002`\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u000e\u001a\u00020\n*\u00060\u0007j\u0002`\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/ParcelStateHelper;", "", "<init>", "()V", "determineParcelState", "Lcom/amazon/rabbit/lasthundredyards/models/ParcelState;", "fulfillment", "Lcom/amazon/lastmile/itinerary/models/Fulfillment;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Fulfillment;", "isReattemptable", "", "(Lcom/amazon/lastmile/itinerary/models/Fulfillment;)Z", "isMissing", "isFailed", "isSuccessful", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ParcelStateHelper {
    @Inject
    public ParcelStateHelper() {
    }

    private final boolean isFailed(Fulfillment fulfillment) {
        if (fulfillment.getReason() == FulfillmentReason.OFF_ROUTE) {
            return true;
        }
        List<ExceptionOption> exceptionOptions = fulfillment.getExceptionOptions();
        if ((exceptionOptions instanceof Collection) && exceptionOptions.isEmpty()) {
            return false;
        }
        Iterator<T> it = exceptionOptions.iterator();
        while (it.hasNext()) {
            if (((ExceptionOption) it.next()).getReason() == fulfillment.getReason()) {
                return true;
            }
        }
        return false;
    }

    private final boolean isMissing(Fulfillment fulfillment) {
        return fulfillment.getReason() == FulfillmentReason.MISSING;
    }

    private final boolean isReattemptable(Fulfillment fulfillment) {
        return fulfillment.getReattemptableOptions().contains(fulfillment.getReason());
    }

    private final boolean isSuccessful(Fulfillment fulfillment) {
        return fulfillment.getSuccessOptions().contains(fulfillment.getReason());
    }

    public ParcelState determineParcelState(Fulfillment fulfillment) {
        Intrinsics.checkNotNullParameter(fulfillment, "fulfillment");
        if (isReattemptable(fulfillment)) {
            return new ParcelState.Reattemptable(isMissing(fulfillment));
        }
        if (isFailed(fulfillment)) {
            return new ParcelState.Failed(isMissing(fulfillment));
        }
        return isSuccessful(fulfillment) ? ParcelState.Successful.INSTANCE : new ParcelState.Pending(false);
    }
}
