package com.amazon.flex.scheduling.navigation;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingTab.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0011\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0014"}, d2 = {"Lcom/amazon/flex/scheduling/navigation/SchedulingTab;", "", "id", "", "defaultIconRes", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getDefaultIconRes", "()I", "TODAY", "OFFERS", "INSTANT_OFFERS", "REQUESTS", "SCHEDULE", "testTag", "getTestTag", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SchedulingTab {
    TODAY("today", R.drawable.ic_scheduling_tab_today),
    OFFERS("offers", R.drawable.ic_scheduling_tab_offers),
    INSTANT_OFFERS("instantOffers", R.drawable.ic_scheduling_tab_instant_offers),
    REQUESTS("requests", R.drawable.ic_scheduling_tab_requests),
    SCHEDULE("schedule", R.drawable.ic_scheduling_tab_schedule);

    private static final String TEST_TAG_PREFIX = "schedulingTab.";
    private final int defaultIconRes;
    private final String id;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SchedulingTab.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/flex/scheduling/navigation/SchedulingTab$Companion;", "", "<init>", "()V", "TEST_TAG_PREFIX", "", "from", "Lcom/amazon/flex/scheduling/navigation/SchedulingTab;", "id", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SchedulingTab from(String id) {
            SchedulingTab next;
            Iterator<SchedulingTab> it = SchedulingTab.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getId(), id)) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    SchedulingTab(String str, int i2) {
        this.id = str;
        this.defaultIconRes = i2;
    }

    public static EnumEntries<SchedulingTab> getEntries() {
        return $ENTRIES;
    }

    public final int getDefaultIconRes() {
        return this.defaultIconRes;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTestTag() {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(TEST_TAG_PREFIX, this.id);
    }
}
