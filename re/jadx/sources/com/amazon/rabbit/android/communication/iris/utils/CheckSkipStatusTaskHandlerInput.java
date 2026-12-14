package com.amazon.rabbit.android.communication.iris.utils;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.communication.iris.accumulateresponse.SheetStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckSkipStatusTaskHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/utils/CheckSkipStatusTaskHandlerInput;", "", "sheetStatuses", "", "Lcom/amazon/rabbit/android/communication/iris/accumulateresponse/SheetStatus;", "<init>", "(Ljava/util/List;)V", "getSheetStatuses", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckSkipStatusTaskHandlerInput {
    private final List<SheetStatus> sheetStatuses;

    public CheckSkipStatusTaskHandlerInput(List<SheetStatus> list) {
        this.sheetStatuses = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckSkipStatusTaskHandlerInput copy$default(CheckSkipStatusTaskHandlerInput checkSkipStatusTaskHandlerInput, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = checkSkipStatusTaskHandlerInput.sheetStatuses;
        }
        return checkSkipStatusTaskHandlerInput.copy(list);
    }

    public final List<SheetStatus> component1() {
        return this.sheetStatuses;
    }

    public final CheckSkipStatusTaskHandlerInput copy(List<SheetStatus> sheetStatuses) {
        return new CheckSkipStatusTaskHandlerInput(sheetStatuses);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckSkipStatusTaskHandlerInput) && Intrinsics.areEqual(this.sheetStatuses, ((CheckSkipStatusTaskHandlerInput) other).sheetStatuses);
    }

    public final List<SheetStatus> getSheetStatuses() {
        return this.sheetStatuses;
    }

    public int hashCode() {
        List<SheetStatus> list = this.sheetStatuses;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("CheckSkipStatusTaskHandlerInput(sheetStatuses=", CrashDetailKeys.CLOSED_PARENTHESIS, this.sheetStatuses);
    }
}
