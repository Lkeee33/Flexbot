package com.amazon.kirchhoff.nodes;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProducerConfig.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/kirchhoff/nodes/ProducerConfig;", "", "identifier", "", "version", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;)V", "getIdentifier", "()Ljava/lang/String;", "getVersion", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ProducerConfig {
    private final String identifier;
    private final CoroutineScope scope;
    private final String version;

    public ProducerConfig(String identifier, String version, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.identifier = identifier;
        this.version = version;
        this.scope = scope;
    }

    public static /* synthetic */ ProducerConfig copy$default(ProducerConfig producerConfig, String str, String str2, CoroutineScope coroutineScope, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = producerConfig.identifier;
        }
        if ((i2 & 2) != 0) {
            str2 = producerConfig.version;
        }
        if ((i2 & 4) != 0) {
            coroutineScope = producerConfig.scope;
        }
        return producerConfig.copy(str, str2, coroutineScope);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final ProducerConfig copy(String identifier, String version, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new ProducerConfig(identifier, version, scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProducerConfig)) {
            return false;
        }
        ProducerConfig producerConfig = (ProducerConfig) other;
        return Intrinsics.areEqual(this.identifier, producerConfig.identifier) && Intrinsics.areEqual(this.version, producerConfig.version) && Intrinsics.areEqual(this.scope, producerConfig.scope);
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.scope.hashCode() + c$$ExternalSyntheticOutline0.m(this.identifier.hashCode() * 31, 31, this.version);
    }

    public String toString() {
        String str = this.identifier;
        String str2 = this.version;
        CoroutineScope coroutineScope = this.scope;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ProducerConfig(identifier=", str, ", version=", str2, ", scope=");
        sbM.append(coroutineScope);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
