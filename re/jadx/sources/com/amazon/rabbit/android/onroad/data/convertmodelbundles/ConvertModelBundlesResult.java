package com.amazon.rabbit.android.onroad.data.convertmodelbundles;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.bundles.FulfillmentBundle;
import com.amazon.lastmile.itinerary.models.bundles.SubstopBundle;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConvertModelBundlesContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u0018\u0010\u0010\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0003HÀ\u0003¢\u0006\u0002\b\u0011J1\u0010\u0012\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u00032\u0012\b\u0002\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/convertmodelbundles/ConvertModelBundlesResult;", "", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/lastmile/itinerary/models/bundles/SubstopBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/SubstopBundle;", "fulfillments", "Lcom/amazon/lastmile/itinerary/models/bundles/FulfillmentBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentBundle;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getSubstops$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "getFulfillments$RabbitAndroidOnRoad_release", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConvertModelBundlesResult {
    private final List<FulfillmentBundle> fulfillments;
    private final List<SubstopBundle> substops;

    public ConvertModelBundlesResult(List<SubstopBundle> substops, List<FulfillmentBundle> fulfillments) {
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(fulfillments, "fulfillments");
        this.substops = substops;
        this.fulfillments = fulfillments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConvertModelBundlesResult copy$default(ConvertModelBundlesResult convertModelBundlesResult, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = convertModelBundlesResult.substops;
        }
        if ((i2 & 2) != 0) {
            list2 = convertModelBundlesResult.fulfillments;
        }
        return convertModelBundlesResult.copy(list, list2);
    }

    public final List<SubstopBundle> component1$RabbitAndroidOnRoad_release() {
        return this.substops;
    }

    public final List<FulfillmentBundle> component2$RabbitAndroidOnRoad_release() {
        return this.fulfillments;
    }

    public final ConvertModelBundlesResult copy(List<SubstopBundle> substops, List<FulfillmentBundle> fulfillments) {
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(fulfillments, "fulfillments");
        return new ConvertModelBundlesResult(substops, fulfillments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConvertModelBundlesResult)) {
            return false;
        }
        ConvertModelBundlesResult convertModelBundlesResult = (ConvertModelBundlesResult) other;
        return Intrinsics.areEqual(this.substops, convertModelBundlesResult.substops) && Intrinsics.areEqual(this.fulfillments, convertModelBundlesResult.fulfillments);
    }

    public final List<FulfillmentBundle> getFulfillments$RabbitAndroidOnRoad_release() {
        return this.fulfillments;
    }

    public final List<SubstopBundle> getSubstops$RabbitAndroidOnRoad_release() {
        return this.substops;
    }

    public int hashCode() {
        return this.fulfillments.hashCode() + (this.substops.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("ConvertModelBundlesResult(substops=", ", fulfillments=", CrashDetailKeys.CLOSED_PARENTHESIS, this.substops, this.fulfillments);
    }
}
