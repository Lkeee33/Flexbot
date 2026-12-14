package com.amazon.rabbit.android.presentation.home.viewmodels;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HomescreenScheduleViewState.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/home/viewmodels/HomescreenScheduleViewState;", "", "<init>", "()V", "Loading", "Error", "DataLoaded", "Lcom/amazon/rabbit/android/presentation/home/viewmodels/HomescreenScheduleViewState$DataLoaded;", "Lcom/amazon/rabbit/android/presentation/home/viewmodels/HomescreenScheduleViewState$Error;", "Lcom/amazon/rabbit/android/presentation/home/viewmodels/HomescreenScheduleViewState$Loading;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class HomescreenScheduleViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: HomescreenScheduleViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/home/viewmodels/HomescreenScheduleViewState$DataLoaded;", "Lcom/amazon/rabbit/android/presentation/home/viewmodels/HomescreenScheduleViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DataLoaded extends HomescreenScheduleViewState {
        public static final int $stable = 0;
        public static final DataLoaded INSTANCE = new DataLoaded();

        private DataLoaded() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DataLoaded);
        }

        public int hashCode() {
            return 1082475873;
        }

        public String toString() {
            return "DataLoaded";
        }
    }

    /* JADX INFO: compiled from: HomescreenScheduleViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/home/viewmodels/HomescreenScheduleViewState$Error;", "Lcom/amazon/rabbit/android/presentation/home/viewmodels/HomescreenScheduleViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends HomescreenScheduleViewState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Error);
        }

        public int hashCode() {
            return -1966289482;
        }

        public String toString() {
            return "Error";
        }
    }

    /* JADX INFO: compiled from: HomescreenScheduleViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/home/viewmodels/HomescreenScheduleViewState$Loading;", "Lcom/amazon/rabbit/android/presentation/home/viewmodels/HomescreenScheduleViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Loading extends HomescreenScheduleViewState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return 1997056362;
        }

        public String toString() {
            return "Loading";
        }
    }

    private HomescreenScheduleViewState() {
    }

    public /* synthetic */ HomescreenScheduleViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
