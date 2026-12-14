package com.amazon.rabbit.android.business.gating;

import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyMetricConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliverEaseGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/DeliverEaseHostScreen;", "", "<init>", "(Ljava/lang/String;I)V", TripSafetyMetricConstants.ACTIVITY_NAVIGATION, "OVERVIEW", "GATHER_EASE", "SCAN", "SELECTION", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DeliverEaseHostScreen {
    NAVIGATION,
    OVERVIEW,
    GATHER_EASE,
    SCAN,
    SELECTION;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: DeliverEaseGate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/DeliverEaseHostScreen$Companion;", "", "<init>", "()V", "isGatherEaseScreen", "", "Lcom/amazon/rabbit/android/business/gating/DeliverEaseHostScreen;", "(Lcom/amazon/rabbit/android/business/gating/DeliverEaseHostScreen;)Z", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isGatherEaseScreen(DeliverEaseHostScreen deliverEaseHostScreen) {
            Intrinsics.checkNotNullParameter(deliverEaseHostScreen, "<this>");
            return deliverEaseHostScreen == DeliverEaseHostScreen.GATHER_EASE;
        }
    }

    public static EnumEntries<DeliverEaseHostScreen> getEntries() {
        return $ENTRIES;
    }
}
