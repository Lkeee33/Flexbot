package com.amazon.rabbit.android.pioneer.api;

import a.C0742g$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: BundleManifest.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bBU\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006."}, d2 = {"Lcom/amazon/rabbit/android/pioneer/api/BundleManifest;", "", "version", "", "contractVersion", "", "bundleUrl", "sha256", "signature", "signatureAlgorithm", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersion", "()Ljava/lang/String;", "getContractVersion", "()I", "getBundleUrl", "getSha256", "getSignature", "getSignatureAlgorithm", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_StandaloneDefaultPermProdRelease", "$serializer", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class BundleManifest {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String bundleUrl;
    private final int contractVersion;
    private final String sha256;
    private final String signature;
    private final String signatureAlgorithm;
    private final String version;

    /* JADX INFO: compiled from: BundleManifest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/api/BundleManifest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/rabbit/android/pioneer/api/BundleManifest;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BundleManifest> serializer() {
            return BundleManifest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ BundleManifest(int i2, String str, int i3, String str2, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i2 & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 31, BundleManifest$$serializer.INSTANCE.getDescriptor());
        }
        this.version = str;
        this.contractVersion = i3;
        this.bundleUrl = str2;
        this.sha256 = str3;
        this.signature = str4;
        if ((i2 & 32) == 0) {
            this.signatureAlgorithm = "";
        } else {
            this.signatureAlgorithm = str5;
        }
    }

    public BundleManifest(String version, int i2, String bundleUrl, String sha256, String signature, String signatureAlgorithm) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(bundleUrl, "bundleUrl");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(signatureAlgorithm, "signatureAlgorithm");
        this.version = version;
        this.contractVersion = i2;
        this.bundleUrl = bundleUrl;
        this.sha256 = sha256;
        this.signature = signature;
        this.signatureAlgorithm = signatureAlgorithm;
    }

    public /* synthetic */ BundleManifest(String str, int i2, String str2, String str3, String str4, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, str3, str4, (i3 & 32) != 0 ? "" : str5);
    }

    public static /* synthetic */ BundleManifest copy$default(BundleManifest bundleManifest, String str, int i2, String str2, String str3, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = bundleManifest.version;
        }
        if ((i3 & 2) != 0) {
            i2 = bundleManifest.contractVersion;
        }
        if ((i3 & 4) != 0) {
            str2 = bundleManifest.bundleUrl;
        }
        if ((i3 & 8) != 0) {
            str3 = bundleManifest.sha256;
        }
        if ((i3 & 16) != 0) {
            str4 = bundleManifest.signature;
        }
        if ((i3 & 32) != 0) {
            str5 = bundleManifest.signatureAlgorithm;
        }
        String str6 = str4;
        String str7 = str5;
        return bundleManifest.copy(str, i2, str2, str3, str6, str7);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_StandaloneDefaultPermProdRelease(BundleManifest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.version);
        output.encodeIntElement(serialDesc, 1, self.contractVersion);
        output.encodeStringElement(serialDesc, 2, self.bundleUrl);
        output.encodeStringElement(serialDesc, 3, self.sha256);
        output.encodeStringElement(serialDesc, 4, self.signature);
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && Intrinsics.areEqual(self.signatureAlgorithm, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 5, self.signatureAlgorithm);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getContractVersion() {
        return this.contractVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBundleUrl() {
        return this.bundleUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSha256() {
        return this.sha256;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSignatureAlgorithm() {
        return this.signatureAlgorithm;
    }

    public final BundleManifest copy(String version, int contractVersion, String bundleUrl, String sha256, String signature, String signatureAlgorithm) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(bundleUrl, "bundleUrl");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(signatureAlgorithm, "signatureAlgorithm");
        return new BundleManifest(version, contractVersion, bundleUrl, sha256, signature, signatureAlgorithm);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundleManifest)) {
            return false;
        }
        BundleManifest bundleManifest = (BundleManifest) other;
        return Intrinsics.areEqual(this.version, bundleManifest.version) && this.contractVersion == bundleManifest.contractVersion && Intrinsics.areEqual(this.bundleUrl, bundleManifest.bundleUrl) && Intrinsics.areEqual(this.sha256, bundleManifest.sha256) && Intrinsics.areEqual(this.signature, bundleManifest.signature) && Intrinsics.areEqual(this.signatureAlgorithm, bundleManifest.signatureAlgorithm);
    }

    public final String getBundleUrl() {
        return this.bundleUrl;
    }

    public final int getContractVersion() {
        return this.contractVersion;
    }

    public final String getSha256() {
        return this.sha256;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getSignatureAlgorithm() {
        return this.signatureAlgorithm;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.signatureAlgorithm.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.contractVersion, this.version.hashCode() * 31, 31), 31, this.bundleUrl), 31, this.sha256), 31, this.signature);
    }

    public String toString() {
        String str = this.version;
        int i2 = this.contractVersion;
        String str2 = this.bundleUrl;
        String str3 = this.sha256;
        String str4 = this.signature;
        String str5 = this.signatureAlgorithm;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "BundleManifest(version=", str, ", contractVersion=", ", bundleUrl=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", sha256=", str3, ", signature=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str4, ", signatureAlgorithm=", str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
