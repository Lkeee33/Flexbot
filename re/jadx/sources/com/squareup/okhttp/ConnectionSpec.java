package com.squareup.okhttp;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.okhttp.internal.Util;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes19.dex */
public final class ConnectionSpec {
    public static final ConnectionSpec CLEARTEXT;
    public static final ConnectionSpec COMPATIBLE_TLS;
    public static final ConnectionSpec MODERN_TLS;
    public final String[] cipherSuites;
    public final boolean supportsTlsExtensions;
    public final boolean tls;
    public final String[] tlsVersions;

    public static final class Builder {
        public String[] cipherSuites;
        public boolean supportsTlsExtensions;
        public final boolean tls;
        public String[] tlsVersions;

        public Builder(ConnectionSpec connectionSpec) {
            this.tls = connectionSpec.tls;
            this.cipherSuites = connectionSpec.cipherSuites;
            this.tlsVersions = connectionSpec.tlsVersions;
            this.supportsTlsExtensions = connectionSpec.supportsTlsExtensions;
        }

        public Builder(boolean z2) {
            this.tls = z2;
        }

        public final void tlsVersions(TlsVersion... tlsVersionArr) {
            if (!this.tls) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[tlsVersionArr.length];
            for (int i2 = 0; i2 < tlsVersionArr.length; i2++) {
                strArr[i2] = tlsVersionArr[i2].javaName;
            }
            this.tlsVersions = strArr;
        }
    }

    static {
        Builder builder = new Builder(true);
        CipherSuite[] cipherSuiteArr = {CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_DHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_DHE_DSS_WITH_AES_128_CBC_SHA, CipherSuite.TLS_DHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        String[] strArr = new String[14];
        for (int i2 = 0; i2 < 14; i2++) {
            strArr[i2] = cipherSuiteArr[i2].javaName;
        }
        builder.cipherSuites = strArr;
        TlsVersion tlsVersion = TlsVersion.TLS_1_2;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_1;
        TlsVersion tlsVersion3 = TlsVersion.TLS_1_0;
        builder.tlsVersions(tlsVersion, tlsVersion2, tlsVersion3);
        if (!builder.tls) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        builder.supportsTlsExtensions = true;
        ConnectionSpec connectionSpec = new ConnectionSpec(builder);
        MODERN_TLS = connectionSpec;
        Builder builder2 = new Builder(connectionSpec);
        builder2.tlsVersions(tlsVersion3);
        if (!builder2.tls) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        builder2.supportsTlsExtensions = true;
        COMPATIBLE_TLS = new ConnectionSpec(builder2);
        CLEARTEXT = new ConnectionSpec(new Builder(false));
    }

    public ConnectionSpec(Builder builder) {
        this.tls = builder.tls;
        this.cipherSuites = builder.cipherSuites;
        this.tlsVersions = builder.tlsVersions;
        this.supportsTlsExtensions = builder.supportsTlsExtensions;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ConnectionSpec)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ConnectionSpec connectionSpec = (ConnectionSpec) obj;
        boolean z2 = connectionSpec.tls;
        boolean z3 = this.tls;
        if (z3 != z2) {
            return false;
        }
        return !z3 || (Arrays.equals(this.cipherSuites, connectionSpec.cipherSuites) && Arrays.equals(this.tlsVersions, connectionSpec.tlsVersions) && this.supportsTlsExtensions == connectionSpec.supportsTlsExtensions);
    }

    public final int hashCode() {
        if (this.tls) {
            return ((((ErrorCode.SYNC_EES + Arrays.hashCode(this.cipherSuites)) * 31) + Arrays.hashCode(this.tlsVersions)) * 31) + (!this.supportsTlsExtensions ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List listImmutableList;
        if (!this.tls) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.cipherSuites;
        if (strArr == null) {
            listImmutableList = null;
        } else {
            CipherSuite[] cipherSuiteArr = new CipherSuite[strArr.length];
            for (int i2 = 0; i2 < strArr.length; i2++) {
                cipherSuiteArr[i2] = CipherSuite.forJavaName(strArr[i2]);
            }
            listImmutableList = Util.immutableList(cipherSuiteArr);
        }
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("ConnectionSpec(cipherSuites=", listImmutableList == null ? "[use default]" : listImmutableList.toString(), ", tlsVersions=");
        String[] strArr2 = this.tlsVersions;
        TlsVersion[] tlsVersionArr = new TlsVersion[strArr2.length];
        for (int i3 = 0; i3 < strArr2.length; i3++) {
            tlsVersionArr[i3] = TlsVersion.forJavaName(strArr2[i3]);
        }
        sbM.append(Util.immutableList(tlsVersionArr));
        sbM.append(", supportsTlsExtensions=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, this.supportsTlsExtensions, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
