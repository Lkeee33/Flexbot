package com.amazon.rabbit.returns.business.packagingreturn;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PackagingReturnInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnEvent;", "", "<init>", "()V", "ScreenLaunched", "PrimaryButtonClicked", "Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnEvent$ScreenLaunched;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PackagingReturnEvent {

    /* JADX INFO: compiled from: PackagingReturnInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends PackagingReturnEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PackagingReturnInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnEvent$ScreenLaunched;", "Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLaunched extends PackagingReturnEvent {
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }
    }

    private PackagingReturnEvent() {
    }

    public /* synthetic */ PackagingReturnEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
