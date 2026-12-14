package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wasteworkflowmanager;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WasteWorkflowManagerInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerViewState;", "", "<init>", "()V", "Loading", "Ready", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerViewState$Loading;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerViewState$Ready;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteWorkflowManagerViewState {

    /* JADX INFO: compiled from: WasteWorkflowManagerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerViewState$Loading;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerViewState;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Loading extends WasteWorkflowManagerViewState {
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WasteWorkflowManagerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerViewState$Ready;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteworkflowmanager/WasteWorkflowManagerViewState;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Ready extends WasteWorkflowManagerViewState {
        public static final Ready INSTANCE = new Ready();

        private Ready() {
            super(null);
        }
    }

    private WasteWorkflowManagerViewState() {
    }

    public /* synthetic */ WasteWorkflowManagerViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
