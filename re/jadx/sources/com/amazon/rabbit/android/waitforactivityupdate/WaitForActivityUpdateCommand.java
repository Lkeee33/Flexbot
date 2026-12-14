package com.amazon.rabbit.android.waitforactivityupdate;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WaitForActivityUpdateInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateCommand;", "", "<init>", "()V", "LoadStop", "RefreshItinerary", "Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateCommand$LoadStop;", "Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateCommand$RefreshItinerary;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WaitForActivityUpdateCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: WaitForActivityUpdateInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateCommand$LoadStop;", "Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LoadStop extends WaitForActivityUpdateCommand {
        public static final int $stable = 0;
        public static final LoadStop INSTANCE = new LoadStop();

        private LoadStop() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WaitForActivityUpdateInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateCommand$RefreshItinerary;", "Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RefreshItinerary extends WaitForActivityUpdateCommand {
        public static final int $stable = 0;
        public static final RefreshItinerary INSTANCE = new RefreshItinerary();

        private RefreshItinerary() {
            super(null);
        }
    }

    private WaitForActivityUpdateCommand() {
    }

    public /* synthetic */ WaitForActivityUpdateCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
