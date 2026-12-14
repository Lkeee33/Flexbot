package com.amazon.rabbit.android.shared.getavailablestoragespace;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetAvailableStorageSpaceResult.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/shared/getavailablestoragespace/GetAvailableStorageSpaceResult;", "", "availableStorageSpaceInBytes", "", "<init>", "(J)V", "getAvailableStorageSpaceInBytes$app_StandaloneDefaultPermProdRelease", "()J", "component1", "component1$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetAvailableStorageSpaceResult {
    public static final int $stable = 0;
    private final long availableStorageSpaceInBytes;

    public GetAvailableStorageSpaceResult(long j2) {
        this.availableStorageSpaceInBytes = j2;
    }

    public static /* synthetic */ GetAvailableStorageSpaceResult copy$default(GetAvailableStorageSpaceResult getAvailableStorageSpaceResult, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = getAvailableStorageSpaceResult.availableStorageSpaceInBytes;
        }
        return getAvailableStorageSpaceResult.copy(j2);
    }

    /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final long getAvailableStorageSpaceInBytes() {
        return this.availableStorageSpaceInBytes;
    }

    public final GetAvailableStorageSpaceResult copy(long availableStorageSpaceInBytes) {
        return new GetAvailableStorageSpaceResult(availableStorageSpaceInBytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetAvailableStorageSpaceResult) && this.availableStorageSpaceInBytes == ((GetAvailableStorageSpaceResult) other).availableStorageSpaceInBytes;
    }

    public final long getAvailableStorageSpaceInBytes$app_StandaloneDefaultPermProdRelease() {
        return this.availableStorageSpaceInBytes;
    }

    public int hashCode() {
        return Long.hashCode(this.availableStorageSpaceInBytes);
    }

    public String toString() {
        return MuxerUtil$$ExternalSyntheticOutline0.m(this.availableStorageSpaceInBytes, "GetAvailableStorageSpaceResult(availableStorageSpaceInBytes=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
