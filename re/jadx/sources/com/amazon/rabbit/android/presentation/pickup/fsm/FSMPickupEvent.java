package com.amazon.rabbit.android.presentation.pickup.fsm;

import a.J$$ExternalSyntheticOutline0;
import a.L$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.android.shared.deeplinking.Deeplink;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FSMPickupInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0010\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0010\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "", "<init>", "()V", "ViewResumed", "ClientOrderIdListReady", "OpenShoppingApp", "ShoppingComplete", "StartPackageScanning", "OrderReady", "ItineraryRefresh", "RefreshPendingOrder", "HelpOptionCallSupport", "DownloadShoppingApp", "SnowAppInstallOverride", "DeeplinkReceived", "RecordViewStateMetric", "RequiredDataNotPresent", "ReadyToLaunchPackageScanning", "FirstTimeExperienceDialogAcknowledged", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$ClientOrderIdListReady;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$DeeplinkReceived;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$DownloadShoppingApp;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$FirstTimeExperienceDialogAcknowledged;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$HelpOptionCallSupport;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$ItineraryRefresh;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$OpenShoppingApp;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$OrderReady;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$ReadyToLaunchPackageScanning;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$RecordViewStateMetric;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$RefreshPendingOrder;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$RequiredDataNotPresent;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$ShoppingComplete;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$SnowAppInstallOverride;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$StartPackageScanning;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$ViewResumed;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FSMPickupEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$ClientOrderIdListReady;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "clientOrderIdList", "", "", "<init>", "(Ljava/util/Set;)V", "getClientOrderIdList", "()Ljava/util/Set;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ClientOrderIdListReady extends FSMPickupEvent {
        public static final int $stable = 8;
        private final Set<String> clientOrderIdList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClientOrderIdListReady(Set<String> clientOrderIdList) {
            super(null);
            Intrinsics.checkNotNullParameter(clientOrderIdList, "clientOrderIdList");
            this.clientOrderIdList = clientOrderIdList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ClientOrderIdListReady copy$default(ClientOrderIdListReady clientOrderIdListReady, Set set, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                set = clientOrderIdListReady.clientOrderIdList;
            }
            return clientOrderIdListReady.copy(set);
        }

        public final Set<String> component1() {
            return this.clientOrderIdList;
        }

        public final ClientOrderIdListReady copy(Set<String> clientOrderIdList) {
            Intrinsics.checkNotNullParameter(clientOrderIdList, "clientOrderIdList");
            return new ClientOrderIdListReady(clientOrderIdList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ClientOrderIdListReady) && Intrinsics.areEqual(this.clientOrderIdList, ((ClientOrderIdListReady) other).clientOrderIdList);
        }

        public final Set<String> getClientOrderIdList() {
            return this.clientOrderIdList;
        }

        public int hashCode() {
            return this.clientOrderIdList.hashCode();
        }

        public String toString() {
            return L$$ExternalSyntheticOutline0.m("ClientOrderIdListReady(clientOrderIdList=", CrashDetailKeys.CLOSED_PARENTHESIS, this.clientOrderIdList);
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$DeeplinkReceived;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "deeplink", "Lcom/amazon/rabbit/android/shared/deeplinking/Deeplink;", "<init>", "(Lcom/amazon/rabbit/android/shared/deeplinking/Deeplink;)V", "getDeeplink", "()Lcom/amazon/rabbit/android/shared/deeplinking/Deeplink;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DeeplinkReceived extends FSMPickupEvent {
        public static final int $stable = Deeplink.$stable;
        private final Deeplink deeplink;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeeplinkReceived(Deeplink deeplink) {
            super(null);
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            this.deeplink = deeplink;
        }

        public static /* synthetic */ DeeplinkReceived copy$default(DeeplinkReceived deeplinkReceived, Deeplink deeplink, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                deeplink = deeplinkReceived.deeplink;
            }
            return deeplinkReceived.copy(deeplink);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Deeplink getDeeplink() {
            return this.deeplink;
        }

        public final DeeplinkReceived copy(Deeplink deeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            return new DeeplinkReceived(deeplink);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeeplinkReceived) && Intrinsics.areEqual(this.deeplink, ((DeeplinkReceived) other).deeplink);
        }

        public final Deeplink getDeeplink() {
            return this.deeplink;
        }

        public int hashCode() {
            return this.deeplink.hashCode();
        }

        public String toString() {
            return "DeeplinkReceived(deeplink=" + this.deeplink + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$DownloadShoppingApp;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DownloadShoppingApp extends FSMPickupEvent {
        public static final int $stable = 0;
        public static final DownloadShoppingApp INSTANCE = new DownloadShoppingApp();

        private DownloadShoppingApp() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$FirstTimeExperienceDialogAcknowledged;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FirstTimeExperienceDialogAcknowledged extends FSMPickupEvent {
        public static final int $stable = 0;
        public static final FirstTimeExperienceDialogAcknowledged INSTANCE = new FirstTimeExperienceDialogAcknowledged();

        private FirstTimeExperienceDialogAcknowledged() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$HelpOptionCallSupport;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HelpOptionCallSupport extends FSMPickupEvent {
        public static final int $stable = 0;
        public static final HelpOptionCallSupport INSTANCE = new HelpOptionCallSupport();

        private HelpOptionCallSupport() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$ItineraryRefresh;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ItineraryRefresh extends FSMPickupEvent {
        public static final int $stable = 0;
        public static final ItineraryRefresh INSTANCE = new ItineraryRefresh();

        private ItineraryRefresh() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$OpenShoppingApp;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "uiElementMetric", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMMetricUIElement;", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMMetricUIElement;)V", "getUiElementMetric", "()Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMMetricUIElement;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OpenShoppingApp extends FSMPickupEvent {
        public static final int $stable = 0;
        private final FSMMetricUIElement uiElementMetric;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenShoppingApp(FSMMetricUIElement uiElementMetric) {
            super(null);
            Intrinsics.checkNotNullParameter(uiElementMetric, "uiElementMetric");
            this.uiElementMetric = uiElementMetric;
        }

        public static /* synthetic */ OpenShoppingApp copy$default(OpenShoppingApp openShoppingApp, FSMMetricUIElement fSMMetricUIElement, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fSMMetricUIElement = openShoppingApp.uiElementMetric;
            }
            return openShoppingApp.copy(fSMMetricUIElement);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FSMMetricUIElement getUiElementMetric() {
            return this.uiElementMetric;
        }

        public final OpenShoppingApp copy(FSMMetricUIElement uiElementMetric) {
            Intrinsics.checkNotNullParameter(uiElementMetric, "uiElementMetric");
            return new OpenShoppingApp(uiElementMetric);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenShoppingApp) && this.uiElementMetric == ((OpenShoppingApp) other).uiElementMetric;
        }

        public final FSMMetricUIElement getUiElementMetric() {
            return this.uiElementMetric;
        }

        public int hashCode() {
            return this.uiElementMetric.hashCode();
        }

        public String toString() {
            return "OpenShoppingApp(uiElementMetric=" + this.uiElementMetric + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$OrderReady;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "isOrderReady", "", "isSyncRequired", "clientOrderIdToTrIdListMap", "", "", "", "<init>", "(ZZLjava/util/Map;)V", "()Z", "getClientOrderIdToTrIdListMap", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OrderReady extends FSMPickupEvent {
        public static final int $stable = 8;
        private final Map<String, List<String>> clientOrderIdToTrIdListMap;
        private final boolean isOrderReady;
        private final boolean isSyncRequired;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OrderReady(boolean z2, boolean z3, Map<String, ? extends List<String>> clientOrderIdToTrIdListMap) {
            super(null);
            Intrinsics.checkNotNullParameter(clientOrderIdToTrIdListMap, "clientOrderIdToTrIdListMap");
            this.isOrderReady = z2;
            this.isSyncRequired = z3;
            this.clientOrderIdToTrIdListMap = clientOrderIdToTrIdListMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderReady copy$default(OrderReady orderReady, boolean z2, boolean z3, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = orderReady.isOrderReady;
            }
            if ((i2 & 2) != 0) {
                z3 = orderReady.isSyncRequired;
            }
            if ((i2 & 4) != 0) {
                map = orderReady.clientOrderIdToTrIdListMap;
            }
            return orderReady.copy(z2, z3, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsOrderReady() {
            return this.isOrderReady;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsSyncRequired() {
            return this.isSyncRequired;
        }

        public final Map<String, List<String>> component3() {
            return this.clientOrderIdToTrIdListMap;
        }

        public final OrderReady copy(boolean isOrderReady, boolean isSyncRequired, Map<String, ? extends List<String>> clientOrderIdToTrIdListMap) {
            Intrinsics.checkNotNullParameter(clientOrderIdToTrIdListMap, "clientOrderIdToTrIdListMap");
            return new OrderReady(isOrderReady, isSyncRequired, clientOrderIdToTrIdListMap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderReady)) {
                return false;
            }
            OrderReady orderReady = (OrderReady) other;
            return this.isOrderReady == orderReady.isOrderReady && this.isSyncRequired == orderReady.isSyncRequired && Intrinsics.areEqual(this.clientOrderIdToTrIdListMap, orderReady.clientOrderIdToTrIdListMap);
        }

        public final Map<String, List<String>> getClientOrderIdToTrIdListMap() {
            return this.clientOrderIdToTrIdListMap;
        }

        public int hashCode() {
            return this.clientOrderIdToTrIdListMap.hashCode() + J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isOrderReady) * 31, 31, this.isSyncRequired);
        }

        public final boolean isOrderReady() {
            return this.isOrderReady;
        }

        public final boolean isSyncRequired() {
            return this.isSyncRequired;
        }

        public String toString() {
            return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.clientOrderIdToTrIdListMap, SavedStateReader$$ExternalSyntheticOutline0.m("OrderReady(isOrderReady=", ", isSyncRequired=", ", clientOrderIdToTrIdListMap=", this.isOrderReady, this.isSyncRequired));
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$ReadyToLaunchPackageScanning;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;)V", "getStopKeysAndSubstopKeys", "()Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReadyToLaunchPackageScanning extends FSMPickupEvent {
        public static final int $stable = 8;
        private final StopKeysAndSubstopKeys stopKeysAndSubstopKeys;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReadyToLaunchPackageScanning(StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
            super(null);
            Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
            this.stopKeysAndSubstopKeys = stopKeysAndSubstopKeys;
        }

        public static /* synthetic */ ReadyToLaunchPackageScanning copy$default(ReadyToLaunchPackageScanning readyToLaunchPackageScanning, StopKeysAndSubstopKeys stopKeysAndSubstopKeys, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stopKeysAndSubstopKeys = readyToLaunchPackageScanning.stopKeysAndSubstopKeys;
            }
            return readyToLaunchPackageScanning.copy(stopKeysAndSubstopKeys);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
            return this.stopKeysAndSubstopKeys;
        }

        public final ReadyToLaunchPackageScanning copy(StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
            Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
            return new ReadyToLaunchPackageScanning(stopKeysAndSubstopKeys);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReadyToLaunchPackageScanning) && Intrinsics.areEqual(this.stopKeysAndSubstopKeys, ((ReadyToLaunchPackageScanning) other).stopKeysAndSubstopKeys);
        }

        public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
            return this.stopKeysAndSubstopKeys;
        }

        public int hashCode() {
            return this.stopKeysAndSubstopKeys.hashCode();
        }

        public String toString() {
            return "ReadyToLaunchPackageScanning(stopKeysAndSubstopKeys=" + this.stopKeysAndSubstopKeys + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$RecordViewStateMetric;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RecordViewStateMetric extends FSMPickupEvent {
        public static final int $stable = 0;
        public static final RecordViewStateMetric INSTANCE = new RecordViewStateMetric();

        private RecordViewStateMetric() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$RefreshPendingOrder;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RefreshPendingOrder extends FSMPickupEvent {
        public static final int $stable = 0;
        public static final RefreshPendingOrder INSTANCE = new RefreshPendingOrder();

        private RefreshPendingOrder() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$RequiredDataNotPresent;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RequiredDataNotPresent extends FSMPickupEvent {
        public static final int $stable = 0;
        public static final RequiredDataNotPresent INSTANCE = new RequiredDataNotPresent();

        private RequiredDataNotPresent() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$ShoppingComplete;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShoppingComplete extends FSMPickupEvent {
        public static final int $stable = 0;
        public static final ShoppingComplete INSTANCE = new ShoppingComplete();

        private ShoppingComplete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$SnowAppInstallOverride;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SnowAppInstallOverride extends FSMPickupEvent {
        public static final int $stable = 0;
        public static final SnowAppInstallOverride INSTANCE = new SnowAppInstallOverride();

        private SnowAppInstallOverride() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$StartPackageScanning;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartPackageScanning extends FSMPickupEvent {
        public static final int $stable = 0;
        public static final StartPackageScanning INSTANCE = new StartPackageScanning();

        private StartPackageScanning() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FSMPickupInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent$ViewResumed;", "Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMPickupEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewResumed extends FSMPickupEvent {
        public static final int $stable = 0;
        public static final ViewResumed INSTANCE = new ViewResumed();

        private ViewResumed() {
            super(null);
        }
    }

    private FSMPickupEvent() {
    }

    public /* synthetic */ FSMPickupEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
