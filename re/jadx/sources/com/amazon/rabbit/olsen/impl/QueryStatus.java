package com.amazon.rabbit.olsen.impl;

import com.amazon.rabbit.flexOnboardingRabbitAndroid.singpass.SingpassFlowHandler;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OlsenQueryEvent.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/olsen/impl/QueryStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "COMPLETED", "INPUT_REQUIRED", "FAILED", "CANCELED", "toEventType", "Lcom/amazon/rabbit/olsen/impl/QueryEventType;", "client-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum QueryStatus {
    COMPLETED("completed"),
    INPUT_REQUIRED("input_required"),
    FAILED(SingpassFlowHandler.STATUS_FAILED),
    CANCELED("canceled");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    /* JADX INFO: compiled from: OlsenQueryEvent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QueryStatus.values().length];
            try {
                iArr[QueryStatus.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QueryStatus.INPUT_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QueryStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QueryStatus.CANCELED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    QueryStatus(String str) {
        this.value = str;
    }

    public static EnumEntries<QueryStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public final QueryEventType toEventType() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return QueryEventType.COMPLETED;
        }
        if (i2 == 2) {
            return QueryEventType.INPUT_REQUIRED;
        }
        if (i2 == 3) {
            return QueryEventType.FAILED;
        }
        if (i2 == 4) {
            return QueryEventType.CANCELED;
        }
        throw new NoWhenBranchMatchedException();
    }
}
