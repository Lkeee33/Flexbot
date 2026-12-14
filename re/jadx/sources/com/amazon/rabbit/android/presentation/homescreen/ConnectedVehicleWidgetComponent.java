package com.amazon.rabbit.android.presentation.homescreen;

import a.C0751n$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.bunny.BunnyGate;
import com.amazon.rabbit.widgets.homescreen.navigation.WorkflowManager;
import com.amazon.rabbit.widgets.homescreen.presenters.WidgetPresenter;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectedVehicleWidgetComponent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t0\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/homescreen/ConnectedVehicleWidgetComponent;", "", "Lcom/amazon/rabbit/android/bunny/BunnyGate;", "bunnyGate", "Lkotlin/Pair;", "", "Lkotlin/Function1;", "Lcom/amazon/rabbit/widgets/homescreen/navigation/WorkflowManager;", "Lcom/amazon/rabbit/widgets/homescreen/presenters/WidgetPresenter;", "Lcom/amazon/rabbit/widgets/homescreen/presenters/WidgetPresenterFactory;", "provideConnectedVehicleWidgetPresenter", "(Lcom/amazon/rabbit/android/bunny/BunnyGate;)Lkotlin/Pair;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectedVehicleWidgetComponent {

    /* JADX INFO: compiled from: ConnectedVehicleWidgetComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Pair<String, Function1<WorkflowManager, WidgetPresenter>> provideConnectedVehicleWidgetPresenter(ConnectedVehicleWidgetComponent connectedVehicleWidgetComponent, BunnyGate bunnyGate) {
            Intrinsics.checkNotNullParameter(bunnyGate, "bunnyGate");
            return ConnectedVehicleWidgetComponent.super.provideConnectedVehicleWidgetPresenter(bunnyGate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static ConnectedVehicleWidgetPresenter provideConnectedVehicleWidgetPresenter$lambda$0(BunnyGate bunnyGate, WorkflowManager workflowManager) {
        Intrinsics.checkNotNullParameter(workflowManager, "workflowManager");
        return new ConnectedVehicleWidgetPresenter(bunnyGate, workflowManager);
    }

    default Pair<String, Function1<WorkflowManager, WidgetPresenter>> provideConnectedVehicleWidgetPresenter(BunnyGate bunnyGate) {
        Intrinsics.checkNotNullParameter(bunnyGate, "bunnyGate");
        return TuplesKt.to("connectedVehicle", new C0751n$$ExternalSyntheticLambda0(bunnyGate, 6));
    }
}
