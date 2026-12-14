package com.amazon.rabbit.android.accesspoints.presentation.reconcileundelivered;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReconcileUndeliveredInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/reconcileundelivered/ReconcileUndeliveredEvent;", "", "<init>", "()V", "PackageInfoRequested", "PrimaryButtonClicked", "Lcom/amazon/rabbit/android/accesspoints/presentation/reconcileundelivered/ReconcileUndeliveredEvent$PackageInfoRequested;", "Lcom/amazon/rabbit/android/accesspoints/presentation/reconcileundelivered/ReconcileUndeliveredEvent$PrimaryButtonClicked;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReconcileUndeliveredEvent {

    /* JADX INFO: compiled from: ReconcileUndeliveredInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/reconcileundelivered/ReconcileUndeliveredEvent$PackageInfoRequested;", "Lcom/amazon/rabbit/android/accesspoints/presentation/reconcileundelivered/ReconcileUndeliveredEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PackageInfoRequested extends ReconcileUndeliveredEvent {
        public static final PackageInfoRequested INSTANCE = new PackageInfoRequested();

        private PackageInfoRequested() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ReconcileUndeliveredInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/reconcileundelivered/ReconcileUndeliveredEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/accesspoints/presentation/reconcileundelivered/ReconcileUndeliveredEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends ReconcileUndeliveredEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    private ReconcileUndeliveredEvent() {
    }

    public /* synthetic */ ReconcileUndeliveredEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
