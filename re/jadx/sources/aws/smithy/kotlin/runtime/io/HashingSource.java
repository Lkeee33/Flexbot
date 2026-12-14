package aws.smithy.kotlin.runtime.io;

import aws.smithy.kotlin.runtime.hashing.HashFunction;
import aws.smithy.kotlin.runtime.io.internal.SdkSourceObserver;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HashingSource.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class HashingSource extends SdkSourceObserver {
    public final HashFunction hash;
    public final SdkSource source;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSource(HashFunction hash, SdkSource source) {
        super(source);
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(source, "source");
        this.hash = hash;
        this.source = source;
    }
}
