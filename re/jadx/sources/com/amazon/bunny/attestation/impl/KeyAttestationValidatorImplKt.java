package com.amazon.bunny.attestation.impl;

import com.google.common.collect.ImmutableSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyAttestationValidatorImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u0019\u0010\u0004\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0019\u0010\u0007\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"BASE_16", "", "BUNNY_PACKAGE_NAME_PREFIX", "", "BUNNY_RELEASE_APK_SIGNATURE_DIGESTS", "Lcom/google/common/collect/ImmutableSet;", "Lkotlin/jvm/internal/EnhancedNullability;", "TRUSTED_ROOT_CERT_SHA_384_DIGESTS", "impl"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class KeyAttestationValidatorImplKt {
    private static final int BASE_16 = 16;
    private static final String BUNNY_PACKAGE_NAME_PREFIX = "com.amazon.bivis.";
    private static final ImmutableSet<String> BUNNY_RELEASE_APK_SIGNATURE_DIGESTS;
    private static final ImmutableSet<String> TRUSTED_ROOT_CERT_SHA_384_DIGESTS;

    static {
        ImmutableSet<String> immutableSetOf = ImmutableSet.of("885e2513e0126884adf05cbea88ca1a558d58cdbcd55e5c49f73c11ba0cae9d2", "e1d80f3d93da917c47240b9002869806b17e4c3b1adbf421f6c51eced9cd7b67", "61301b7237b5eb5f5cb9c491b97a332b4d0c5a0b4b88be96aae7312ae6066eea");
        Intrinsics.checkNotNullExpressionValue(immutableSetOf, "of(...)");
        BUNNY_RELEASE_APK_SIGNATURE_DIGESTS = immutableSetOf;
        ImmutableSet<String> immutableSetOf2 = ImmutableSet.of("404a546be81d6789f2c2ee4d61fdeac32abf4f35cf2250bae2cfabf5c5d3dc652950da1c763067f027ea37f4f0ca376c", "af249f667db087aab323f5b3b5f526274918e8bbb92b2b1f882a9d9d0f6e4109b0ebd9080e9487b120933fee1197e4ef", "cb312ba940ae0a4a6e9e5b7796782bb7eea9994c17fa4d69f7a46ad4d02307228b0fb5472ad9c1569c39ac923e9ca13b", "932f8fed25062270577b8c49430abbd49f0ed361d49e6888889ed4f17b79c9823b2cb58a42c338d7b300fd88826a5610", "21765a3fe1ccf9b89a0011f5f395a5cd5092228075c8f5734f427d41afe680a0223b4da23713f9526ef29d0addf8bd9b", "68249cf9f32b522df3e19814935e190d0b83d4b0b3af0c3d2f44d21560adb68e0c1799fcafb0c7a123817f8f89a5c1dd", "ff813db6412ce80ca953da86a2d3a7888c280194900eb6d6ebb6e6336f4d1c60336fe6064dd25700e58be2c244426de1", "f39e123c314498bcabd5f45e210bfb4e9b88331c996329f1f73f5fe19bc5b92dba526d3b1f57935d819434373199bc13", "a9c749988f49b3ef7ea7a0690bab682b456eb4da1034e25e3f999aedd97b1cfe514a55fa313ded14a1f56205a82df51e", "7ad01daee03df377ce0227b0d7adc3e90abb02e54da6ac273c330e72a2ff47f734bf1f71993667db22f96316596b2b10", "ec96bb4e4c367f02cd10226373f0ef8356010890ad5ab2a8d445ae8639473d1ec6cae0f68a7d91b2e7296451f1cd5792");
        Intrinsics.checkNotNullExpressionValue(immutableSetOf2, "of(...)");
        TRUSTED_ROOT_CERT_SHA_384_DIGESTS = immutableSetOf2;
    }
}
