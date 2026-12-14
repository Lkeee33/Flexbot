package com.amazon.location.interfaces.mock;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MockStatus.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000e"}, d2 = {"Lcom/amazon/location/interfaces/mock/MockStatus;", "", "<init>", "(Ljava/lang/String;I)V", "MOCKED", "NOT_MOCKED", "GPS_ISSUE", MetricsConstants.DESCRIPTION, "", "getDescription", "()Ljava/lang/String;", "isMockingEnabled", "", "()Z", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MockStatus {
    MOCKED,
    NOT_MOCKED,
    GPS_ISSUE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: MockStatus.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MockStatus.values().length];
            try {
                iArr[MockStatus.MOCKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MockStatus.GPS_ISSUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MockStatus.NOT_MOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<MockStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return "mocked";
        }
        if (i2 == 2) {
            return "gpsIssue";
        }
        if (i2 == 3) {
            return "notMocked";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean isMockingEnabled() {
        return this == MOCKED;
    }
}
