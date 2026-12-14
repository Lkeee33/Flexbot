package com.amazon.lastmile.itinerary.models;

import app.cash.sqldelight.db.SqlPreparedStatement;
import com.amazon.rabbit.android.communication.brics.conversationcoordinator.ConversationCoordinatorRouter;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class ItineraryQueries$$ExternalSyntheticLambda107 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ItineraryQueries$$ExternalSyntheticLambda107(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ItineraryQueries.updateContainer$lambda$0((com.amazon.lastmile.itinerary.models.sql.Container) this.f$0, (ItineraryQueries) this.f$1, (SqlPreparedStatement) obj);
            default:
                return ConversationCoordinatorRouter.handleCommand$lambda$10((ConversationCoordinatorRouter) this.f$0, (RabbitMetric) this.f$1, ((Integer) obj).intValue());
        }
    }
}
