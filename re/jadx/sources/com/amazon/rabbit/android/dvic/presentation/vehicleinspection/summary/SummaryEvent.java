package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.summary;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SummaryContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryEvent;", "", "<init>", "()V", "Confirmed", "BackPressed", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryEvent$BackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryEvent$Confirmed;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SummaryEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SummaryContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryEvent$BackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BackPressed extends SummaryEvent {
        public static final int $stable = 0;
        public static final BackPressed INSTANCE = new BackPressed();

        private BackPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SummaryContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryEvent$Confirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Confirmed extends SummaryEvent {
        public static final int $stable = 0;
        public static final Confirmed INSTANCE = new Confirmed();

        private Confirmed() {
            super(null);
        }
    }

    private SummaryEvent() {
    }

    public /* synthetic */ SummaryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
