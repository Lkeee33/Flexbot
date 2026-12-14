package com.amplifyframework.storage;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.annotations.InternalAmplifyApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StorageBucket.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0018\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÀ\u0001¢\u0006\u0002\b\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amplifyframework/storage/ResolvedStorageBucket;", "Lcom/amplifyframework/storage/StorageBucket;", "bucketInfo", "Lcom/amplifyframework/storage/BucketInfo;", "<init>", "(Lcom/amplifyframework/storage/BucketInfo;)V", "getBucketInfo", "()Lcom/amplifyframework/storage/BucketInfo;", "component1", "copy", "copy$core_release", "equals", "", "other", "", "hashCode", "", "toString", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final /* data */ class ResolvedStorageBucket extends StorageBucket {
    private final BucketInfo bucketInfo;

    public ResolvedStorageBucket(BucketInfo bucketInfo) {
        Intrinsics.checkNotNullParameter(bucketInfo, "bucketInfo");
        this.bucketInfo = bucketInfo;
    }

    public static /* synthetic */ ResolvedStorageBucket copy$core_release$default(ResolvedStorageBucket resolvedStorageBucket, BucketInfo bucketInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bucketInfo = resolvedStorageBucket.bucketInfo;
        }
        return resolvedStorageBucket.copy$core_release(bucketInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BucketInfo getBucketInfo() {
        return this.bucketInfo;
    }

    public final ResolvedStorageBucket copy$core_release(BucketInfo bucketInfo) {
        Intrinsics.checkNotNullParameter(bucketInfo, "bucketInfo");
        return new ResolvedStorageBucket(bucketInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ResolvedStorageBucket) && Intrinsics.areEqual(this.bucketInfo, ((ResolvedStorageBucket) other).bucketInfo);
    }

    public final BucketInfo getBucketInfo() {
        return this.bucketInfo;
    }

    public int hashCode() {
        return this.bucketInfo.hashCode();
    }

    public String toString() {
        return "ResolvedStorageBucket(bucketInfo=" + this.bucketInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
