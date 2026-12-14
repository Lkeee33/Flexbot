package com.amazon.rabbit.android.presentation.workschedule.presentation;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WorkScheduleViewState.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/workschedule/presentation/WorkScheduleViewState;", "", "<init>", "()V", "Loading", "Error", "DataLoaded", "Lcom/amazon/rabbit/android/presentation/workschedule/presentation/WorkScheduleViewState$DataLoaded;", "Lcom/amazon/rabbit/android/presentation/workschedule/presentation/WorkScheduleViewState$Error;", "Lcom/amazon/rabbit/android/presentation/workschedule/presentation/WorkScheduleViewState$Loading;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WorkScheduleViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: WorkScheduleViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/workschedule/presentation/WorkScheduleViewState$DataLoaded;", "Lcom/amazon/rabbit/android/presentation/workschedule/presentation/WorkScheduleViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DataLoaded extends WorkScheduleViewState {
        public static final int $stable = 0;
        public static final DataLoaded INSTANCE = new DataLoaded();

        private DataLoaded() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WorkScheduleViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/workschedule/presentation/WorkScheduleViewState$Error;", "Lcom/amazon/rabbit/android/presentation/workschedule/presentation/WorkScheduleViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Error extends WorkScheduleViewState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WorkScheduleViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/workschedule/presentation/WorkScheduleViewState$Loading;", "Lcom/amazon/rabbit/android/presentation/workschedule/presentation/WorkScheduleViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Loading extends WorkScheduleViewState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    private WorkScheduleViewState() {
    }

    public /* synthetic */ WorkScheduleViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
