package com.amazon.rabbitjj.jackjack;

import android.util.Log;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesDeliveryMetadataStore;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HandedOffDeliveryMarker.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/HandedOffDeliveryMarker;", "", "metadataStore", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesDeliveryMetadataStore;", "<init>", "(Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesDeliveryMetadataStore;)V", "onDeliveryWritten", "", "handoffSubstopId", "", QueryValidator.TR_ID_PARAM, "", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HandedOffDeliveryMarker {

    @Deprecated
    public static final String TAG = "HandedOffDeliveryMarker";
    private final ConnectedDevicesDeliveryMetadataStore metadataStore;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: HandedOffDeliveryMarker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/HandedOffDeliveryMarker$Companion;", "", "<init>", "()V", "TAG", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public HandedOffDeliveryMarker(ConnectedDevicesDeliveryMetadataStore metadataStore) {
        Intrinsics.checkNotNullParameter(metadataStore, "metadataStore");
        this.metadataStore = metadataStore;
    }

    public final void onDeliveryWritten(String handoffSubstopId, List<String> transportRequestIds) {
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        if (handoffSubstopId == null) {
            return;
        }
        if (transportRequestIds.isEmpty()) {
            FloatFloatMap$$ExternalSyntheticOutline0.m("onDeliveryWritten: handed-off substop ", handoffSubstopId, " has no TRs to mark", TAG);
            return;
        }
        Iterator<T> it = transportRequestIds.iterator();
        while (it.hasNext()) {
            this.metadataStore.putMetadata((String) it.next(), ConnectedDevicesDeliveryMetadataStore.INSTANCE.getSMART_GLASSES_METADATA());
        }
        Log.i(TAG, "onDeliveryWritten: marked " + transportRequestIds.size() + " TRs on handed-off substop " + handoffSubstopId);
    }
}
