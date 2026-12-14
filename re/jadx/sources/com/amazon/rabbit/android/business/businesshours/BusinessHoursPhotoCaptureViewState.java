package com.amazon.rabbit.android.business.businesshours;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureViewState;", "", "<init>", "()V", "TakingPhoto", "ReviewingPhoto", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureViewState$ReviewingPhoto;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureViewState$TakingPhoto;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BusinessHoursPhotoCaptureViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureViewState$ReviewingPhoto;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReviewingPhoto extends BusinessHoursPhotoCaptureViewState {
        public static final int $stable = 0;
        public static final ReviewingPhoto INSTANCE = new ReviewingPhoto();

        private ReviewingPhoto() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursPhotoCaptureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureViewState$TakingPhoto;", "Lcom/amazon/rabbit/android/business/businesshours/BusinessHoursPhotoCaptureViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TakingPhoto extends BusinessHoursPhotoCaptureViewState {
        public static final int $stable = 0;
        public static final TakingPhoto INSTANCE = new TakingPhoto();

        private TakingPhoto() {
            super(null);
        }
    }

    private BusinessHoursPhotoCaptureViewState() {
    }

    public /* synthetic */ BusinessHoursPhotoCaptureViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
