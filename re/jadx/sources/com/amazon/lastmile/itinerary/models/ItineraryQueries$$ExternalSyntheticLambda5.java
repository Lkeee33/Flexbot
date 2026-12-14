package com.amazon.lastmile.itinerary.models;

import app.cash.sqldelight.db.SqlPreparedStatement;
import com.amazon.rabbit.android.onroad.core.data.disposition.DeliveryOption;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class ItineraryQueries$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ItineraryQueries$$ExternalSyntheticLambda5(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ItineraryQueries.updateItineraryVersion$lambda$0((ItineraryQueries) this.f$0, (com.amazon.lastmile.itinerary.models.sql.ItineraryVersion) this.f$1, (SqlPreparedStatement) obj);
            default:
                return ((DeliveryActivity) this.f$0).lambda$updateRecipientName$6((DeliveryOption) this.f$1, (Boolean) obj);
        }
    }
}
