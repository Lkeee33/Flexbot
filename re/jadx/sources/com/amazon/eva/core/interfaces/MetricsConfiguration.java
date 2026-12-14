package com.amazon.eva.core.interfaces;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: EVAFeatureConfiguration.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B3\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006$"}, d2 = {"Lcom/amazon/eva/core/interfaces/MetricsConfiguration;", "", "enabled", "", "anonymize", "aggregate", "<init>", "(ZZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEnabled", "()Z", "getAnonymize", "getAggregate", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$eva_core_interfaces_public_release", "$serializer", "Companion", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class MetricsConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean aggregate;
    private final boolean anonymize;
    private final boolean enabled;

    /* JADX INFO: compiled from: EVAFeatureConfiguration.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/eva/core/interfaces/MetricsConfiguration$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/eva/core/interfaces/MetricsConfiguration;", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<MetricsConfiguration> serializer() {
            return MetricsConfiguration$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ MetricsConfiguration(int i2, boolean z2, boolean z3, boolean z4, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, MetricsConfiguration$$serializer.INSTANCE.getDescriptor());
        }
        this.enabled = z2;
        this.anonymize = z3;
        this.aggregate = z4;
    }

    public MetricsConfiguration(boolean z2, boolean z3, boolean z4) {
        this.enabled = z2;
        this.anonymize = z3;
        this.aggregate = z4;
    }

    public static /* synthetic */ MetricsConfiguration copy$default(MetricsConfiguration metricsConfiguration, boolean z2, boolean z3, boolean z4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = metricsConfiguration.enabled;
        }
        if ((i2 & 2) != 0) {
            z3 = metricsConfiguration.anonymize;
        }
        if ((i2 & 4) != 0) {
            z4 = metricsConfiguration.aggregate;
        }
        return metricsConfiguration.copy(z2, z3, z4);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$eva_core_interfaces_public_release(MetricsConfiguration self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeBooleanElement(serialDesc, 0, self.enabled);
        output.encodeBooleanElement(serialDesc, 1, self.anonymize);
        output.encodeBooleanElement(serialDesc, 2, self.aggregate);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAnonymize() {
        return this.anonymize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAggregate() {
        return this.aggregate;
    }

    public final MetricsConfiguration copy(boolean enabled, boolean anonymize, boolean aggregate) {
        return new MetricsConfiguration(enabled, anonymize, aggregate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricsConfiguration)) {
            return false;
        }
        MetricsConfiguration metricsConfiguration = (MetricsConfiguration) other;
        return this.enabled == metricsConfiguration.enabled && this.anonymize == metricsConfiguration.anonymize && this.aggregate == metricsConfiguration.aggregate;
    }

    public final boolean getAggregate() {
        return this.aggregate;
    }

    public final boolean getAnonymize() {
        return this.anonymize;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.aggregate) + J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.enabled) * 31, 31, this.anonymize);
    }

    public String toString() {
        boolean z2 = this.enabled;
        boolean z3 = this.anonymize;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(SavedStateReader$$ExternalSyntheticOutline0.m("MetricsConfiguration(enabled=", ", anonymize=", ", aggregate=", z2, z3), this.aggregate, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
