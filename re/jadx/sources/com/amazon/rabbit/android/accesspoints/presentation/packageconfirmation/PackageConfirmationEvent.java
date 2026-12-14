package com.amazon.rabbit.android.accesspoints.presentation.packageconfirmation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PackageConfirmationInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationEvent;", "", "<init>", "()V", "ScreenLoaded", "ConfirmClicked", "Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationEvent$ConfirmClicked;", "Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationEvent$ScreenLoaded;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PackageConfirmationEvent {

    /* JADX INFO: compiled from: PackageConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationEvent$ConfirmClicked;", "Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ConfirmClicked extends PackageConfirmationEvent {
        public static final ConfirmClicked INSTANCE = new ConfirmClicked();

        private ConfirmClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PackageConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationEvent$ScreenLoaded;", "Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLoaded extends PackageConfirmationEvent {
        public static final ScreenLoaded INSTANCE = new ScreenLoaded();

        private ScreenLoaded() {
            super(null);
        }
    }

    private PackageConfirmationEvent() {
    }

    public /* synthetic */ PackageConfirmationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
