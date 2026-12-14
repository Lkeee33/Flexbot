package com.amazon.flex.scheduling.dashboard;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 com.amazon.flex.scheduling.dashboard.TodayDashboardEntrance, still in use, count: 1, list:
  (r0v2 com.amazon.flex.scheduling.dashboard.TodayDashboardEntrance) from 0x0052: FILLED_NEW_ARRAY 
  (r0v2 com.amazon.flex.scheduling.dashboard.TodayDashboardEntrance)
  (r1v3 com.amazon.flex.scheduling.dashboard.TodayDashboardEntrance)
 A[WRAPPED] elemType: com.amazon.flex.scheduling.dashboard.TodayDashboardEntrance
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: TodayDashboardEntrance.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/TodayDashboardEntrance;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "INSTANT_OFFERS", "EXCLUSIVE_OFFERS", "OFFERS", "REQUESTS", "SCHEDULE", "testTag", "getTestTag", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TodayDashboardEntrance {
    INSTANT_OFFERS("instantOffers"),
    EXCLUSIVE_OFFERS("exclusiveOffers"),
    OFFERS("offers"),
    REQUESTS("requests"),
    SCHEDULE("schedule");

    private static final String TEST_TAG_PREFIX = "todayDashboard.";
    private final String id;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<TodayDashboardEntrance> ROW_ORDER = CollectionsKt__CollectionsKt.listOf((Object[]) new TodayDashboardEntrance[]{new TodayDashboardEntrance("offers"), new TodayDashboardEntrance("requests")});

    /* JADX INFO: compiled from: TodayDashboardEntrance.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/TodayDashboardEntrance$Companion;", "", "<init>", "()V", "TEST_TAG_PREFIX", "", "ROW_ORDER", "", "Lcom/amazon/flex/scheduling/dashboard/TodayDashboardEntrance;", "getROW_ORDER", "()Ljava/util/List;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<TodayDashboardEntrance> getROW_ORDER() {
            return TodayDashboardEntrance.ROW_ORDER;
        }
    }

    static {
    }

    private TodayDashboardEntrance(String str) {
        super(str, i);
        this.id = str;
    }

    public static EnumEntries<TodayDashboardEntrance> getEntries() {
        return $ENTRIES;
    }

    public static TodayDashboardEntrance valueOf(String str) {
        return (TodayDashboardEntrance) Enum.valueOf(TodayDashboardEntrance.class, str);
    }

    public static TodayDashboardEntrance[] values() {
        return (TodayDashboardEntrance[]) $VALUES.clone();
    }

    public final String getId() {
        return this.id;
    }

    public final String getTestTag() {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(TEST_TAG_PREFIX, this.id);
    }
}
