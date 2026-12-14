package com.amazon.jjcomms.transport;

import androidx.compose.foundation.text.input.internal.TextFieldDragAndDropNode_androidKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.navigation3.runtime.SaveableStateHolderNavEntryDecorator;
import com.amazon.flex.scheduling.analytics.metrics.UIMetric;
import com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails.AssignmentDetailsView;
import com.amazon.flextelephonyauditing.model.CallHistoryRecord;
import com.amazon.jackjack.datamodels.events;
import com.amazon.lastmile.itinerary.dao.ItineraryDatabaseProviderKt;
import com.amazon.lastmile.mobile.network.barcode.discovery.DiscoveryPresenter;
import com.amazon.lastmile.mobile.network.barcode.discovery.DiscoveryPresenterImpl;
import com.amazon.rabbit.android.business.scancompliance.CallStatusAdapter;
import com.amazon.rabbit.android.shared.statemachine.SimpleStatelessStateMachineLauncher;
import com.amazon.rabbit.platform.tasks.statemachine.StateMachineLaunchRequest;
import com.swmansion.rnscreens.gamma.stack.header.StackHeaderCoordinatorLayout;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class HeartbeatManagerImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ HeartbeatManagerImpl$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return Boolean.valueOf(HeartbeatManagerImpl.handlePong$lambda$0((events.Event.HeartbeatPong) obj2, (Map.Entry) obj));
            case 1:
                return Boolean.valueOf(TextFieldDragAndDropNode_androidKt.textFieldDragAndDropNode$lambda$0((Function0) obj2, (DragAndDropEvent) obj));
            case 2:
                return SaveableStateHolderNavEntryDecorator._init_$lambda$0((SaveableStateHolder) obj2, obj);
            case 3:
                return AssignmentDetailsView.lateForfeitConfirmationDialog_delegate$lambda$0$0((AssignmentDetailsView) obj2, (UIMetric) obj);
            case 4:
                return ItineraryDatabaseProviderKt.createItineraryDatabase$lambda$0((SerializersModule) obj2, (JsonBuilder) obj);
            case 5:
                return DiscoveryPresenterImpl.present$lambda$0$0((DiscoveryPresenterImpl) obj2, (DiscoveryPresenter.Event) obj);
            case 6:
                return ((CallStatusAdapter) obj2).toPrint((CallHistoryRecord) obj);
            case 7:
                return SimpleStatelessStateMachineLauncher.buildStateMachineLaunchRequest$lambda$0((Function1) obj2, (StateMachineLaunchRequest) obj);
            default:
                return StackHeaderCoordinatorLayout.headerCoordinator$lambda$0((StackHeaderCoordinatorLayout) obj2, ((Integer) obj).intValue());
        }
    }
}
