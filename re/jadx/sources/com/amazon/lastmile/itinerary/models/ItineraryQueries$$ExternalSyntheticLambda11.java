package com.amazon.lastmile.itinerary.models;

import app.cash.sqldelight.db.SqlCursor;
import com.amazon.flex.scheduling.offers.requestoffers.OfferGroupsEvent;
import com.amazon.flex.scheduling.offers.requestoffers.RequestOffersInteractor;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.permissions.DeviceFeatureRequestWorkflow;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function11;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class ItineraryQueries$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ItineraryQueries$$ExternalSyntheticLambda11(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ItineraryQueries.getPackagesForStop$lambda$0((Function11) this.f$0, (ItineraryQueries) this.f$1, (SqlCursor) obj);
            case 1:
                return RequestOffersInteractor.onEvent$lambda$2((OfferGroupsEvent.OnOfferGroupsReceived) this.f$0, (RequestOffersInteractor) this.f$1, (List) obj);
            default:
                return DeviceFeatureRequestWorkflow.render$lambda$7$lambda$5((DeviceFeatureRequestWorkflow) this.f$0, (DeviceFeatureRequestWorkflow.Props) this.f$1, (WorkflowAction.Updater) obj);
        }
    }
}
