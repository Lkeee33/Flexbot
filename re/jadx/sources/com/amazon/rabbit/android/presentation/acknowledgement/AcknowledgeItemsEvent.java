package com.amazon.rabbit.android.presentation.acknowledgement;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AcknowledgeItemsInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsEvent;", "", "<init>", "()V", "Initialize", "PrimaryButtonClicked", "BackPressed", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsEvent$BackPressed;", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsEvent$Initialize;", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsEvent$PrimaryButtonClicked;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AcknowledgeItemsEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AcknowledgeItemsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsEvent$BackPressed;", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BackPressed extends AcknowledgeItemsEvent {
        public static final int $stable = 0;
        public static final BackPressed INSTANCE = new BackPressed();

        private BackPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AcknowledgeItemsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsEvent$Initialize;", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends AcknowledgeItemsEvent {
        public static final int $stable = 0;
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AcknowledgeItemsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends AcknowledgeItemsEvent {
        public static final int $stable = 0;
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    private AcknowledgeItemsEvent() {
    }

    public /* synthetic */ AcknowledgeItemsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
