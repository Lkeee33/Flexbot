package com.amazon.rabbit.returns.business.manualentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PackageIdEntryInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryViewState;", "", "<init>", "()V", "Init", "IncorrectPackageEntered", "AlreadyPackageScanned", "Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryViewState$AlreadyPackageScanned;", "Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryViewState$IncorrectPackageEntered;", "Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryViewState$Init;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PackageIdEntryViewState {

    /* JADX INFO: compiled from: PackageIdEntryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryViewState$AlreadyPackageScanned;", "Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryViewState;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AlreadyPackageScanned extends PackageIdEntryViewState {
        public static final AlreadyPackageScanned INSTANCE = new AlreadyPackageScanned();

        private AlreadyPackageScanned() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PackageIdEntryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryViewState$IncorrectPackageEntered;", "Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryViewState;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class IncorrectPackageEntered extends PackageIdEntryViewState {
        public static final IncorrectPackageEntered INSTANCE = new IncorrectPackageEntered();

        private IncorrectPackageEntered() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PackageIdEntryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryViewState$Init;", "Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryViewState;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends PackageIdEntryViewState {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    private PackageIdEntryViewState() {
    }

    public /* synthetic */ PackageIdEntryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
