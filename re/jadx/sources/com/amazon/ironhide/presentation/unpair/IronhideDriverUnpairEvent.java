package com.amazon.ironhide.presentation.unpair;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: IronhideDriverUnpairInteractor.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/ironhide/presentation/unpair/IronhideDriverUnpairEvent;", "", "<init>", "()V", "ScreenLaunched", "PrimaryButtonClicked", "Lcom/amazon/ironhide/presentation/unpair/IronhideDriverUnpairEvent$PrimaryButtonClicked;", "Lcom/amazon/ironhide/presentation/unpair/IronhideDriverUnpairEvent$ScreenLaunched;", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class IronhideDriverUnpairEvent {

    /* JADX INFO: compiled from: IronhideDriverUnpairInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/ironhide/presentation/unpair/IronhideDriverUnpairEvent$PrimaryButtonClicked;", "Lcom/amazon/ironhide/presentation/unpair/IronhideDriverUnpairEvent;", "<init>", "()V", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends IronhideDriverUnpairEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: IronhideDriverUnpairInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/ironhide/presentation/unpair/IronhideDriverUnpairEvent$ScreenLaunched;", "Lcom/amazon/ironhide/presentation/unpair/IronhideDriverUnpairEvent;", "<init>", "()V", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLaunched extends IronhideDriverUnpairEvent {
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }
    }

    private IronhideDriverUnpairEvent() {
    }

    public /* synthetic */ IronhideDriverUnpairEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
