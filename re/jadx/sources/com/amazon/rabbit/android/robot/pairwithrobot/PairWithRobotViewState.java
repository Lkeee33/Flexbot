package com.amazon.rabbit.android.robot.pairwithrobot;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PairWithRobotInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotViewState;", "", "<init>", "()V", "Syncing", "ScanningBarcode", "SyncingFailed", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotViewState$ScanningBarcode;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotViewState$Syncing;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotViewState$SyncingFailed;", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PairWithRobotViewState {

    /* JADX INFO: compiled from: PairWithRobotInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotViewState$ScanningBarcode;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanningBarcode extends PairWithRobotViewState {
        public static final ScanningBarcode INSTANCE = new ScanningBarcode();

        private ScanningBarcode() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ScanningBarcode);
        }

        public int hashCode() {
            return -1134460063;
        }

        public String toString() {
            return "ScanningBarcode";
        }
    }

    /* JADX INFO: compiled from: PairWithRobotInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotViewState$Syncing;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Syncing extends PairWithRobotViewState {
        public static final Syncing INSTANCE = new Syncing();

        private Syncing() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Syncing);
        }

        public int hashCode() {
            return 1031567929;
        }

        public String toString() {
            return "Syncing";
        }
    }

    /* JADX INFO: compiled from: PairWithRobotInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotViewState$SyncingFailed;", "Lcom/amazon/rabbit/android/robot/pairwithrobot/PairWithRobotViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SyncingFailed extends PairWithRobotViewState {
        public static final SyncingFailed INSTANCE = new SyncingFailed();

        private SyncingFailed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SyncingFailed);
        }

        public int hashCode() {
            return 754428886;
        }

        public String toString() {
            return "SyncingFailed";
        }
    }

    private PairWithRobotViewState() {
    }

    public /* synthetic */ PairWithRobotViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
