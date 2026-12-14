package com.amazon.flex.rabbit.sentinel.takeSelfie.decider;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.dao.SentinelDataStore;
import com.amazon.flex.rabbit.sentinel.dao.data.SentinelDataStoreSharedPrefKey;
import com.amazon.flex.rabbit.sentinel.takeSelfie.decider.data.RabbitWorkflowName;
import com.amazon.flex.rabbit.sentinel.takeSelfie.decider.data.SentinelTakeSelfieDeciderData;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import java.util.Random;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HubSentinelTakeSelfieDecider.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/HubSentinelTakeSelfieDecider;", "Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/SentinelTakeSelfieDecider;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "SELFIE_ELIGIBILITY_PERCENTAGE_DURING_CHECK_IN_FOR_HUB_DRIVER", "", "randomUtil", "Ljava/util/Random;", "shouldTakeSelfie", "", "selfieInstruction", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "sentinelTakeSelfieDeciderData", "Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/data/SentinelTakeSelfieDeciderData;", "shouldTakeSelfieDuringCheckIn", "shouldTakeSelfieDuringOOR", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HubSentinelTakeSelfieDecider implements SentinelTakeSelfieDecider {
    public static final int $stable = 8;
    private final String TAG = "SentinelTakeSelfieDecider";
    private final int SELFIE_ELIGIBILITY_PERCENTAGE_DURING_CHECK_IN_FOR_HUB_DRIVER = 20;
    private final Random randomUtil = new Random();

    /* JADX INFO: compiled from: HubSentinelTakeSelfieDecider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RabbitWorkflowName.values().length];
            try {
                iArr[RabbitWorkflowName.CHECK_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RabbitWorkflowName.OUT_ON_ROAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public HubSentinelTakeSelfieDecider() {
    }

    private final boolean shouldTakeSelfieDuringCheckIn(SentinelTakeSelfieDeciderData sentinelTakeSelfieDeciderData) {
        SentinelDataStore sentinelDataStore = sentinelTakeSelfieDeciderData.getSentinelDataStore();
        SentinelDataStoreSharedPrefKey sentinelDataStoreSharedPrefKey = SentinelDataStoreSharedPrefKey.SHOULD_TAKE_SELFIE_FOR_HUB_DURING_CHECK_IN_KEY;
        Boolean bool = (Boolean) sentinelDataStore.get(sentinelDataStoreSharedPrefKey);
        if (!Intrinsics.areEqual(Boolean.FALSE, bool)) {
            int iNextInt = this.randomUtil.nextInt(100);
            Boolean boolValueOf = Boolean.valueOf(iNextInt <= this.SELFIE_ELIGIBILITY_PERCENTAGE_DURING_CHECK_IN_FOR_HUB_DRIVER);
            RLog.i(this.TAG, "Generated random number is [%s] with threshold [%s] for transporterId [%s]", Integer.valueOf(iNextInt), Integer.valueOf(this.SELFIE_ELIGIBILITY_PERCENTAGE_DURING_CHECK_IN_FOR_HUB_DRIVER), sentinelTakeSelfieDeciderData.getTransporterDataStore().getTransporterId());
            sentinelTakeSelfieDeciderData.getSentinelDataStore().set(sentinelDataStoreSharedPrefKey, boolValueOf);
            bool = boolValueOf;
        }
        return bool.booleanValue();
    }

    private final boolean shouldTakeSelfieDuringOOR(SentinelTakeSelfieDeciderData sentinelTakeSelfieDeciderData) {
        SentinelDataStore sentinelDataStore = sentinelTakeSelfieDeciderData.getSentinelDataStore();
        SentinelDataStoreSharedPrefKey sentinelDataStoreSharedPrefKey = SentinelDataStoreSharedPrefKey.SHOULD_TAKE_SELFIE_FOR_HUB_DURING_OOR_KEY;
        Boolean bool = (Boolean) sentinelDataStore.get(sentinelDataStoreSharedPrefKey);
        if (!Intrinsics.areEqual(Boolean.FALSE, bool)) {
            bool = Boolean.TRUE;
            int size = sentinelTakeSelfieDeciderData.getStopsDataStore().getStops().size() - 1;
            if (size > 0) {
                int iNextInt = this.randomUtil.nextInt(100);
                int completedStopCount = (sentinelTakeSelfieDeciderData.getStopsDataStore().getCompletedStopCount() * 100) / size;
                Boolean boolValueOf = Boolean.valueOf(iNextInt <= completedStopCount);
                RLog.i(this.TAG, "Generated random number is [%s] with threshold [%s] for transporterId [%s]", Integer.valueOf(iNextInt), Integer.valueOf(completedStopCount), sentinelTakeSelfieDeciderData.getTransporterDataStore().getTransporterId());
                bool = boolValueOf;
            }
            sentinelTakeSelfieDeciderData.getSentinelDataStore().set(sentinelDataStoreSharedPrefKey, bool);
        }
        return bool.booleanValue();
    }

    @Override // com.amazon.flex.rabbit.sentinel.takeSelfie.decider.SentinelTakeSelfieDecider
    public boolean shouldTakeSelfie(Instruction selfieInstruction, SentinelTakeSelfieDeciderData sentinelTakeSelfieDeciderData) {
        Intrinsics.checkNotNullParameter(sentinelTakeSelfieDeciderData, "sentinelTakeSelfieDeciderData");
        if (selfieInstruction == null) {
            return false;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[sentinelTakeSelfieDeciderData.getRabbitWorkflowName().ordinal()];
        if (i2 == 1) {
            return shouldTakeSelfieDuringCheckIn(sentinelTakeSelfieDeciderData);
        }
        if (i2 == 2) {
            return shouldTakeSelfieDuringOOR(sentinelTakeSelfieDeciderData);
        }
        throw new NoWhenBranchMatchedException();
    }
}
