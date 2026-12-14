package com.amazon.rabbit.android.thirdpartylockers.presentation.slotaccess;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SlotAccessInteractor.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent;", "", "<init>", "()V", "ScreenLoaded", "PrimaryButtonClicked", "ConfirmationPositive", "ConfirmationNegative", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent$ConfirmationNegative;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent$ConfirmationPositive;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent$ScreenLoaded;", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SlotAccessEvent {

    /* JADX INFO: compiled from: SlotAccessInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent$ConfirmationNegative;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent;", "<init>", "()V", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ConfirmationNegative extends SlotAccessEvent {
        public static final ConfirmationNegative INSTANCE = new ConfirmationNegative();

        private ConfirmationNegative() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SlotAccessInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent$ConfirmationPositive;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent;", "<init>", "()V", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ConfirmationPositive extends SlotAccessEvent {
        public static final ConfirmationPositive INSTANCE = new ConfirmationPositive();

        private ConfirmationPositive() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SlotAccessInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent;", "<init>", "()V", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends SlotAccessEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SlotAccessInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent$ScreenLoaded;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessEvent;", "<init>", "()V", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLoaded extends SlotAccessEvent {
        public static final ScreenLoaded INSTANCE = new ScreenLoaded();

        private ScreenLoaded() {
            super(null);
        }
    }

    private SlotAccessEvent() {
    }

    public /* synthetic */ SlotAccessEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
