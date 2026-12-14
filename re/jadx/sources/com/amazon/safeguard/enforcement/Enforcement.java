package com.amazon.safeguard.enforcement;

import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import v.i$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: Enforcement.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002!\"B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bBA\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006#"}, d2 = {"Lcom/amazon/safeguard/enforcement/Enforcement;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "type", "Lcom/amazon/safeguard/enforcement/EnforcementType;", "severity", "Lcom/amazon/safeguard/enforcement/EnforcementSeverity;", "subtype", "", "<init>", "(JLcom/amazon/safeguard/enforcement/EnforcementType;Lcom/amazon/safeguard/enforcement/EnforcementSeverity;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLcom/amazon/safeguard/enforcement/EnforcementType;Lcom/amazon/safeguard/enforcement/EnforcementSeverity;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimestamp", "()J", "getType", "()Lcom/amazon/safeguard/enforcement/EnforcementType;", "getSeverity", "()Lcom/amazon/safeguard/enforcement/EnforcementSeverity;", "getSubtype", "()Ljava/lang/String;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$enforcement_public_release", "$serializer", "Companion", "enforcement-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final class Enforcement {
    private final EnforcementSeverity severity;
    private final String subtype;
    private final long timestamp;
    private final EnforcementType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new i$$ExternalSyntheticLambda1(6)), null, null};

    /* JADX INFO: compiled from: Enforcement.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/safeguard/enforcement/Enforcement$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/safeguard/enforcement/Enforcement;", "enforcement-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Enforcement> serializer() {
            return Enforcement$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Enforcement(int i2, long j2, EnforcementType enforcementType, EnforcementSeverity enforcementSeverity, String str, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, Enforcement$$serializer.INSTANCE.getDescriptor());
        }
        this.timestamp = j2;
        this.type = enforcementType;
        if ((i2 & 4) == 0) {
            this.severity = null;
        } else {
            this.severity = enforcementSeverity;
        }
        if ((i2 & 8) == 0) {
            this.subtype = null;
        } else {
            this.subtype = str;
        }
    }

    public Enforcement(long j2, EnforcementType type, EnforcementSeverity enforcementSeverity, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.timestamp = j2;
        this.type = type;
        this.severity = enforcementSeverity;
        this.subtype = str;
    }

    public /* synthetic */ Enforcement(long j2, EnforcementType enforcementType, EnforcementSeverity enforcementSeverity, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, enforcementType, (i2 & 4) != 0 ? null : enforcementSeverity, (i2 & 8) != 0 ? null : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.amazon.safeguard.enforcement.EnforcementType", EnforcementType.values());
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$enforcement_public_release(Enforcement self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.timestamp);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.type);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.severity != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, EnforcementSeverity$$serializer.INSTANCE, self.severity);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.subtype == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.subtype);
    }

    public final EnforcementSeverity getSeverity() {
        return this.severity;
    }

    public final String getSubtype() {
        return this.subtype;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final EnforcementType getType() {
        return this.type;
    }
}
