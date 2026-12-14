package com.amazon.rabbit.blockextension.taskhandlers.extensionoffermodal;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.blockextension.taskhandlers.CompareAgainstSntpTimeTask;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExtensionOfferModalContract.kt */
/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalContract;", "", CompareAgainstSntpTimeTask.EXPIRE_TIME_KEY, "", "<init>", "(J)V", "getExpirationTimeEpochSeconds", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExtensionOfferModalContract {
    public static final int $stable = 0;
    private final long expirationTimeEpochSeconds;

    public ExtensionOfferModalContract(long j2) {
        this.expirationTimeEpochSeconds = j2;
    }

    public static /* synthetic */ ExtensionOfferModalContract copy$default(ExtensionOfferModalContract extensionOfferModalContract, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = extensionOfferModalContract.expirationTimeEpochSeconds;
        }
        return extensionOfferModalContract.copy(j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getExpirationTimeEpochSeconds() {
        return this.expirationTimeEpochSeconds;
    }

    public final ExtensionOfferModalContract copy(long expirationTimeEpochSeconds) {
        return new ExtensionOfferModalContract(expirationTimeEpochSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ExtensionOfferModalContract) && this.expirationTimeEpochSeconds == ((ExtensionOfferModalContract) other).expirationTimeEpochSeconds;
    }

    public final long getExpirationTimeEpochSeconds() {
        return this.expirationTimeEpochSeconds;
    }

    public int hashCode() {
        return Long.hashCode(this.expirationTimeEpochSeconds);
    }

    public String toString() {
        return MuxerUtil$$ExternalSyntheticOutline0.m(this.expirationTimeEpochSeconds, "ExtensionOfferModalContract(expirationTimeEpochSeconds=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
