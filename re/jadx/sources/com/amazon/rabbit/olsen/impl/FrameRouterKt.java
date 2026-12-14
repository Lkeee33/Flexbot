package com.amazon.rabbit.olsen.impl;

import com.amazon.rabbit.olsen.ResponseStatus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: FrameRouter.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toQueryStatus", "Lcom/amazon/rabbit/olsen/impl/QueryStatus;", "Lcom/amazon/rabbit/olsen/ResponseStatus;", "client-impl.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FrameRouterKt {

    /* JADX INFO: compiled from: FrameRouter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResponseStatus.values().length];
            try {
                iArr[ResponseStatus.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResponseStatus.INPUT_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ResponseStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ResponseStatus.CANCELED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QueryStatus toQueryStatus(ResponseStatus responseStatus) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[responseStatus.ordinal()];
        if (i2 == 1) {
            return QueryStatus.COMPLETED;
        }
        if (i2 == 2) {
            return QueryStatus.INPUT_REQUIRED;
        }
        if (i2 == 3) {
            return QueryStatus.FAILED;
        }
        if (i2 == 4) {
            return QueryStatus.CANCELED;
        }
        throw new NoWhenBranchMatchedException();
    }
}
