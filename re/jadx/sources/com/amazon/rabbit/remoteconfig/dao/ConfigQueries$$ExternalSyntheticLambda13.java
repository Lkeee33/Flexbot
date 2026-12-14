package com.amazon.rabbit.remoteconfig.dao;

import app.cash.sqldelight.db.SqlPreparedStatement;
import com.amazon.lastmile.incidentreport.backstack.PresenterBackstackScope;
import com.amazon.lastmile.incidentreport.presentation.NeededMedicalAttentionPresenterImpl;
import com.amazon.lastmile.incidentreport.presentation.SelectionQuestionPresenter;
import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.amazon.lastmile.itinerary.models.sql.SubstopPosition;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ConfigQueries$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ConfigQueries$$ExternalSyntheticLambda13(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ConfigQueries.insertConfigCacheEntry$lambda$0((String) this.f$0, (String) this.f$1, (SqlPreparedStatement) obj);
            case 1:
                return NeededMedicalAttentionPresenterImpl.present$lambda$1$0((PresenterBackstackScope) this.f$0, (NeededMedicalAttentionPresenterImpl) this.f$1, (SelectionQuestionPresenter.Event) obj);
            default:
                return ItineraryQueries.addSubstopPosition$lambda$0((SubstopPosition) this.f$0, (ItineraryQueries) this.f$1, (SqlPreparedStatement) obj);
        }
    }
}
