package com.amplifyframework.storage;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StorageBucket.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amplifyframework/storage/StorageBucket;", "", "<init>", "()V", "Companion", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class StorageBucket {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: StorageBucket.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/amplifyframework/storage/StorageBucket$Companion;", "", "<init>", "()V", "fromOutputs", "Lcom/amplifyframework/storage/StorageBucket;", "name", "", "fromBucketInfo", "bucketInfo", "Lcom/amplifyframework/storage/BucketInfo;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final StorageBucket fromBucketInfo(BucketInfo bucketInfo) {
            Intrinsics.checkNotNullParameter(bucketInfo, "bucketInfo");
            return new ResolvedStorageBucket(bucketInfo);
        }

        @JvmStatic
        public final StorageBucket fromOutputs(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new OutputsStorageBucket(name);
        }
    }

    @JvmStatic
    public static final StorageBucket fromBucketInfo(BucketInfo bucketInfo) {
        return INSTANCE.fromBucketInfo(bucketInfo);
    }

    @JvmStatic
    public static final StorageBucket fromOutputs(String str) {
        return INSTANCE.fromOutputs(str);
    }
}
