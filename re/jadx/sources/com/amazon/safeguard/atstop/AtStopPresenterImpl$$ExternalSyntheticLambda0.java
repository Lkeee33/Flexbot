package com.amazon.safeguard.atstop;

import androidx.compose.runtime.State;
import app.cash.sqldelight.db.SqlCursor;
import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.amazon.safeguard.atstop.api.AtStopPresenter;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function19;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class AtStopPresenterImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ AtStopPresenterImpl$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return AtStopPresenterImpl.present$lambda$1$0$0((AtStopPresenterImpl) this.f$0, (State) this.f$1, (AtStopPresenter.Event) obj);
            default:
                return ItineraryQueries.getAddressesByIds$lambda$0((Function19) this.f$0, (ItineraryQueries) this.f$1, (SqlCursor) obj);
        }
    }
}
