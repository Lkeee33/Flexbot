package com.amazon.rabbit.android.onroad.core.lhyscan;

import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LHYScanGate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\bf\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0012\u0010\u0011\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/lhyscan/LHYScanGate;", "", "shouldLaunchScanV2", "", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "ftuxBannerMaxCountPerSession", "", "getFtuxBannerMaxCountPerSession", "()I", "ftuxBannerDurationMs", "", "getFtuxBannerDurationMs", "()J", "ftuxBannerExtraCountForMls", "getFtuxBannerExtraCountForMls", "isPackageDetailsExpandedByDefault", "()Z", "Companion", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LHYScanGate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int DEFAULT_FTUX_COUNT = 3;
    public static final int DEFAULT_FTUX_DURATION_SECONDS = 5;
    public static final int DEFAULT_FTUX_MLS_EXTRA_COUNT = 1;

    /* JADX INFO: compiled from: LHYScanGate.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/lhyscan/LHYScanGate$Companion;", "", "<init>", "()V", "DEFAULT_FTUX_COUNT", "", "DEFAULT_FTUX_DURATION_SECONDS", "DEFAULT_FTUX_MLS_EXTRA_COUNT", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int DEFAULT_FTUX_COUNT = 3;
        public static final int DEFAULT_FTUX_DURATION_SECONDS = 5;
        public static final int DEFAULT_FTUX_MLS_EXTRA_COUNT = 1;

        private Companion() {
        }
    }

    long getFtuxBannerDurationMs();

    int getFtuxBannerExtraCountForMls();

    int getFtuxBannerMaxCountPerSession();

    boolean isPackageDetailsExpandedByDefault();

    boolean shouldLaunchScanV2(List<TransportRequest> transportRequests);
}
