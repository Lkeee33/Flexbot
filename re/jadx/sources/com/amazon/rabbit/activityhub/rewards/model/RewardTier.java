package com.amazon.rabbit.activityhub.rewards.model;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.amazon.rabbit.activityhub.rewards.model.RewardTier, still in use, count: 1, list:
  (r0v0 com.amazon.rabbit.activityhub.rewards.model.RewardTier) from 0x0046: SPUT (r0v0 com.amazon.rabbit.activityhub.rewards.model.RewardTier) com.amazon.rabbit.activityhub.rewards.model.RewardTier.defaultRewardTier com.amazon.rabbit.activityhub.rewards.model.RewardTier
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
/* JADX INFO: compiled from: RewardTier.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\n8F¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardTier;", "", "<init>", "(Ljava/lang/String;I)V", RewardTiers.TIER_0, RewardTiers.TIER_1, RewardTiers.TIER_2, RewardTiers.TIER_3, RewardTiers.TIER_4, "tierValue", "", "getTierValue$annotations", "()V", "getTierValue", "()J", "Companion", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardTier {
    TIER_0,
    TIER_1,
    TIER_2,
    TIER_3,
    TIER_4;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final RewardTier defaultRewardTier = new RewardTier();

    /* JADX INFO: compiled from: RewardTier.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardTier$Companion;", "", "<init>", "()V", "defaultRewardTier", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardTier;", "from", "tierName", "", "tierValue", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RewardTier from(long tierValue) {
            RewardTier next;
            Iterator<RewardTier> it = RewardTier.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.getTierValue() != tierValue);
            RewardTier rewardTier = next;
            return rewardTier == null ? RewardTier.defaultRewardTier : rewardTier;
        }

        public final RewardTier from(String tierName) {
            RewardTier next;
            Intrinsics.checkNotNullParameter(tierName, "tierName");
            Iterator<RewardTier> it = RewardTier.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.name(), tierName));
            RewardTier rewardTier = next;
            return rewardTier == null ? RewardTier.defaultRewardTier : rewardTier;
        }
    }

    /* JADX INFO: compiled from: RewardTier.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RewardTier.values().length];
            try {
                iArr[RewardTier.TIER_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RewardTier.TIER_1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RewardTier.TIER_2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RewardTier.TIER_3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RewardTier.TIER_4.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
    }

    private RewardTier() {
        super(str, i);
    }

    public static EnumEntries<RewardTier> getEntries() {
        return $ENTRIES;
    }

    public static /* synthetic */ void getTierValue$annotations() {
    }

    public static RewardTier valueOf(String str) {
        return (RewardTier) Enum.valueOf(RewardTier.class, str);
    }

    public static RewardTier[] values() {
        return (RewardTier[]) $VALUES.clone();
    }

    public final long getTierValue() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return 0L;
        }
        if (i2 == 2) {
            return 1L;
        }
        if (i2 == 3) {
            return 2L;
        }
        if (i2 == 4) {
            return 3L;
        }
        if (i2 == 5) {
            return 4L;
        }
        throw new NoWhenBranchMatchedException();
    }
}
