package com.amazon.rabbit.android.communication.iris.accumulateresponse;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccumulateResponseTaskHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/accumulateresponse/SheetStatus;", "", "identifier", "", "skipped", "", "<init>", "(Ljava/lang/String;Z)V", "getIdentifier", "()Ljava/lang/String;", "getSkipped", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SheetStatus {
    private final String identifier;
    private final boolean skipped;

    public SheetStatus(String identifier, boolean z2) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.identifier = identifier;
        this.skipped = z2;
    }

    public static /* synthetic */ SheetStatus copy$default(SheetStatus sheetStatus, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sheetStatus.identifier;
        }
        if ((i2 & 2) != 0) {
            z2 = sheetStatus.skipped;
        }
        return sheetStatus.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSkipped() {
        return this.skipped;
    }

    public final SheetStatus copy(String identifier, boolean skipped) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new SheetStatus(identifier, skipped);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SheetStatus)) {
            return false;
        }
        SheetStatus sheetStatus = (SheetStatus) other;
        return Intrinsics.areEqual(this.identifier, sheetStatus.identifier) && this.skipped == sheetStatus.skipped;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final boolean getSkipped() {
        return this.skipped;
    }

    public int hashCode() {
        return Boolean.hashCode(this.skipped) + (this.identifier.hashCode() * 31);
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("SheetStatus(identifier=", this.identifier, ", skipped=", CrashDetailKeys.CLOSED_PARENTHESIS, this.skipped);
    }
}
