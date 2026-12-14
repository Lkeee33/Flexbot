package com.amazon.rabbit.android.onroad.wasteservices.workflowmanager;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WasteServicesWorkflowManagerInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/wasteservices/workflowmanager/WasteServicesWorkflowManagerState;", "", "<init>", "()V", "Loading", "Ready", "Lcom/amazon/rabbit/android/onroad/wasteservices/workflowmanager/WasteServicesWorkflowManagerState$Loading;", "Lcom/amazon/rabbit/android/onroad/wasteservices/workflowmanager/WasteServicesWorkflowManagerState$Ready;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteServicesWorkflowManagerState {

    /* JADX INFO: compiled from: WasteServicesWorkflowManagerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/wasteservices/workflowmanager/WasteServicesWorkflowManagerState$Loading;", "Lcom/amazon/rabbit/android/onroad/wasteservices/workflowmanager/WasteServicesWorkflowManagerState;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Loading extends WasteServicesWorkflowManagerState {
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WasteServicesWorkflowManagerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/wasteservices/workflowmanager/WasteServicesWorkflowManagerState$Ready;", "Lcom/amazon/rabbit/android/onroad/wasteservices/workflowmanager/WasteServicesWorkflowManagerState;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Ready extends WasteServicesWorkflowManagerState {
        public static final Ready INSTANCE = new Ready();

        private Ready() {
            super(null);
        }
    }

    private WasteServicesWorkflowManagerState() {
    }

    public /* synthetic */ WasteServicesWorkflowManagerState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
