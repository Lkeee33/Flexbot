package com.amazon.lastmile.mobile.cache;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AssetServiceConfiguration.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\r\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bB'\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/mobile/cache/AssetServiceConfiguration;", "", "cacheSizeInBytes", "", "concurrentFetches", "", "fetcher", "Lcom/amazon/lastmile/mobile/cache/AssetFetcher;", "extraKeyMaterial", "", "<init>", "(Ljava/lang/Long;ILcom/amazon/lastmile/mobile/cache/AssetFetcher;[B)V", "(Ljava/lang/Long;ILcom/amazon/lastmile/mobile/cache/AssetFetcher;)V", "getCacheSizeInBytes", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getConcurrentFetches", "()I", "getFetcher", "()Lcom/amazon/lastmile/mobile/cache/AssetFetcher;", "getExtraKeyMaterial", "()[B", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AssetServiceConfiguration {
    private final Long cacheSizeInBytes;
    private final int concurrentFetches;
    private final byte[] extraKeyMaterial;
    private final AssetFetcher fetcher;

    public AssetServiceConfiguration(Long l2, int i2, AssetFetcher assetFetcher) {
        this(l2, i2, assetFetcher, null);
    }

    public /* synthetic */ AssetServiceConfiguration(Long l2, int i2, AssetFetcher assetFetcher, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(l2, (i3 & 2) != 0 ? 5 : i2, assetFetcher);
    }

    public AssetServiceConfiguration(Long l2, int i2, AssetFetcher assetFetcher, byte[] bArr) {
        this.cacheSizeInBytes = l2;
        this.concurrentFetches = i2;
        this.fetcher = assetFetcher;
        this.extraKeyMaterial = bArr;
    }

    public /* synthetic */ AssetServiceConfiguration(Long l2, int i2, AssetFetcher assetFetcher, byte[] bArr, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(l2, (i3 & 2) != 0 ? 5 : i2, (i3 & 4) != 0 ? null : assetFetcher, (i3 & 8) != 0 ? null : bArr);
    }

    public final Long getCacheSizeInBytes() {
        return this.cacheSizeInBytes;
    }

    public final int getConcurrentFetches() {
        return this.concurrentFetches;
    }

    public final byte[] getExtraKeyMaterial() {
        return this.extraKeyMaterial;
    }

    public final AssetFetcher getFetcher() {
        return this.fetcher;
    }
}
