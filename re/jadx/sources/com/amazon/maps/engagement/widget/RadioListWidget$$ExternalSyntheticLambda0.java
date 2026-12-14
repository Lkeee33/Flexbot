package com.amazon.maps.engagement.widget;

import android.view.View;
import androidx.compose.foundation.text.selection.SelectableInfo;
import androidx.compose.foundation.text.selection.SelectionLayoutKt;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.amazon.flex.scheduling.analytics.metrics.UIMetric;
import com.amazon.flex.scheduling.offers.filterdetails.presentation.FilterDetailsFragment;
import com.amazon.flex.scheduling.offers.requestoffers.RequestOffersView;
import com.amazon.flex.scheduling.vegas.presentation.views.adapters.FilterChipCustomAdapter;
import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.amazon.rabbit.android.eis.LifecycleStateHandler;
import com.amazon.rabbit.returns.business.revy.adolselection.taskhandler.ADOLSelectionAction;
import com.amazon.rabbit.returns.business.revy.adolselection.taskhandler.ADOLSelectionTaskHandlerRouter;
import com.amazon.rabbit.widgets.homescreen.models.WidgetModel;
import com.amazon.rabbit.widgets.homescreen.presenters.widgets.DriverSupportWidgetPresenter;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class RadioListWidget$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RadioListWidget$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return RadioListWidget.lambda$0$0((RadioListWidget) obj2, (View) obj);
            case 1:
                return SelectionLayoutKt.isCollapsed$lambda$0((Ref$BooleanRef) obj2, (SelectableInfo) obj);
            case 2:
                return FilterDetailsFragment.subscribeToViewModelObservers$lambda$1$0((FilterDetailsFragment) obj2, ((Boolean) obj).booleanValue());
            case 3:
                return RequestOffersView.filterClickUnit$lambda$0((RequestOffersView) obj2, (UIMetric) obj);
            case 4:
                return FilterChipCustomAdapter.deliveryRequestFilterClickUnit$lambda$0((FilterChipCustomAdapter) obj2, (UIMetric) obj);
            case 5:
                return ItineraryQueries.removeWorkflowConstruct$lambda$0((String) obj2, (SqlPreparedStatement) obj);
            case 6:
                return LifecycleStateHandler.onCreate$lambda$0((LifecycleStateHandler) obj2, (Map) obj);
            case 7:
                return ADOLSelectionTaskHandlerRouter.attachScreen$lambda$3((ADOLSelectionTaskHandlerRouter) obj2, (ADOLSelectionAction) obj);
            default:
                return DriverSupportWidgetPresenter.present$lambda$1$0((DriverSupportWidgetPresenter) obj2, (WidgetModel.SingleEventWidget) obj);
        }
    }
}
