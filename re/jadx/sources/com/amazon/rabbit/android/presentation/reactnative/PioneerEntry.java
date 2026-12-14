package com.amazon.rabbit.android.presentation.reactnative;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PioneerLauncher.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u000f2\u00020\u0001:\b\b\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry;", "", "routeName", "", "<init>", "(Ljava/lang/String;)V", "getRouteName", "()Ljava/lang/String;", "Checkin", "Dvic", "Sentinel", "RouteAssignment", "Pickup", "ItinerarySummary", "Homescreen", "Companion", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$Checkin;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$Dvic;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$Homescreen;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$ItinerarySummary;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$Pickup;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$RouteAssignment;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$Sentinel;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PioneerEntry {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final PioneerEntry DEFAULT = Checkin.INSTANCE;
    private final String routeName;

    /* JADX INFO: compiled from: PioneerLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$Checkin;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Checkin extends PioneerEntry {
        public static final int $stable = 0;
        public static final Checkin INSTANCE = new Checkin();

        private Checkin() {
            super("CheckinFlow", null);
        }
    }

    /* JADX INFO: compiled from: PioneerLauncher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$Companion;", "", "<init>", "()V", TakePhotoTaskHandlerContractKt.DEFAULT, "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry;", "getDEFAULT", "()Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PioneerEntry getDEFAULT() {
            return PioneerEntry.DEFAULT;
        }
    }

    /* JADX INFO: compiled from: PioneerLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$Dvic;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Dvic extends PioneerEntry {
        public static final int $stable = 0;
        public static final Dvic INSTANCE = new Dvic();

        private Dvic() {
            super("DvicFlow", null);
        }
    }

    /* JADX INFO: compiled from: PioneerLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$Homescreen;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Homescreen extends PioneerEntry {
        public static final int $stable = 0;
        public static final Homescreen INSTANCE = new Homescreen();

        private Homescreen() {
            super("HomescreenFlow", null);
        }
    }

    /* JADX INFO: compiled from: PioneerLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$ItinerarySummary;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ItinerarySummary extends PioneerEntry {
        public static final int $stable = 0;
        public static final ItinerarySummary INSTANCE = new ItinerarySummary();

        private ItinerarySummary() {
            super("ItinerarySummaryFlow", null);
        }
    }

    /* JADX INFO: compiled from: PioneerLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$Pickup;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Pickup extends PioneerEntry {
        public static final int $stable = 0;
        public static final Pickup INSTANCE = new Pickup();

        private Pickup() {
            super("PickupFlow", null);
        }
    }

    /* JADX INFO: compiled from: PioneerLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$RouteAssignment;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RouteAssignment extends PioneerEntry {
        public static final int $stable = 0;
        public static final RouteAssignment INSTANCE = new RouteAssignment();

        private RouteAssignment() {
            super("RouteAssignmentFlow", null);
        }
    }

    /* JADX INFO: compiled from: PioneerLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry$Sentinel;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerEntry;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Sentinel extends PioneerEntry {
        public static final int $stable = 0;
        public static final Sentinel INSTANCE = new Sentinel();

        private Sentinel() {
            super("SentinelFlow", null);
        }
    }

    private PioneerEntry(String str) {
        this.routeName = str;
    }

    public /* synthetic */ PioneerEntry(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getRouteName() {
        return this.routeName;
    }
}
