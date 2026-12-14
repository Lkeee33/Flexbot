package com.amazon.lastmile.itinerary.models;

import app.cash.sqldelight.db.SqlPreparedStatement;
import com.amazon.rabbit.android.stopdetail.PresentStopDetailView;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class ItineraryQueries$$ExternalSyntheticLambda101 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ ItineraryQueries$$ExternalSyntheticLambda101(String str, int i2) {
        this.$r8$classId = i2;
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        String str = this.f$0;
        switch (i2) {
            case 0:
                return ItineraryQueries.removeStop$lambda$0(str, (SqlPreparedStatement) obj);
            default:
                return Boolean.valueOf(PresentStopDetailView.scrollToPackage$lambda$1(str, (TreeNodeValue) obj));
        }
    }
}
