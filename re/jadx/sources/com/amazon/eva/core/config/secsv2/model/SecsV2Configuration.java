package com.amazon.eva.core.config.secsv2.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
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
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import r.P$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: SecsV2Configuration.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B?\u0012*\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00030\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tBS\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012,\u0010\u0002\u001a(\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0003\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ-\u0010\u0016\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00030\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003JC\u0010\u0018\u001a\u00020\u00002,\b\u0002\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00030\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0004HÖ\u0081\u0004J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R@\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00030\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/amazon/eva/core/config/secsv2/model/SecsV2Configuration;", "", "configuration", "", "", "Lcom/amazon/eva/core/config/secsv2/model/AttributeContext;", "metadata", "Lcom/amazon/eva/core/config/secsv2/model/DiagnosticMetadata;", "<init>", "(Ljava/util/Map;Lcom/amazon/eva/core/config/secsv2/model/DiagnosticMetadata;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/Map;Lcom/amazon/eva/core/config/secsv2/model/DiagnosticMetadata;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getConfiguration$annotations", "()V", "getConfiguration", "()Ljava/util/Map;", "getMetadata$annotations", "getMetadata", "()Lcom/amazon/eva/core/config/secsv2/model/DiagnosticMetadata;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$secs_v2_public_release", "$serializer", "Companion", "secs-v2-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SecsV2Configuration {
    private final Map<String, Map<String, Map<String, AttributeContext>>> configuration;
    private final DiagnosticMetadata metadata;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new P$$ExternalSyntheticLambda0(2)), null};

    /* JADX INFO: compiled from: SecsV2Configuration.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/eva/core/config/secsv2/model/SecsV2Configuration$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/eva/core/config/secsv2/model/SecsV2Configuration;", "secs-v2-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SecsV2Configuration> serializer() {
            return SecsV2Configuration$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SecsV2Configuration(int i2, Map map, DiagnosticMetadata diagnosticMetadata, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, SecsV2Configuration$$serializer.INSTANCE.getDescriptor());
        }
        this.configuration = map;
        if ((i2 & 2) == 0) {
            this.metadata = null;
        } else {
            this.metadata = diagnosticMetadata;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SecsV2Configuration(Map<String, ? extends Map<String, ? extends Map<String, AttributeContext>>> configuration, DiagnosticMetadata diagnosticMetadata) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.configuration = configuration;
        this.metadata = diagnosticMetadata;
    }

    public /* synthetic */ SecsV2Configuration(Map map, DiagnosticMetadata diagnosticMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i2 & 2) != 0 ? null : diagnosticMetadata);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new LinkedHashMapSerializer(stringSerializer, new LinkedHashMapSerializer(stringSerializer, new LinkedHashMapSerializer(stringSerializer, AttributeContext$$serializer.INSTANCE)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SecsV2Configuration copy$default(SecsV2Configuration secsV2Configuration, Map map, DiagnosticMetadata diagnosticMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = secsV2Configuration.configuration;
        }
        if ((i2 & 2) != 0) {
            diagnosticMetadata = secsV2Configuration.metadata;
        }
        return secsV2Configuration.copy(map, diagnosticMetadata);
    }

    public static /* synthetic */ void getConfiguration$annotations() {
    }

    public static /* synthetic */ void getMetadata$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$secs_v2_public_release(SecsV2Configuration self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.configuration);
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.metadata == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 1, DiagnosticMetadata$$serializer.INSTANCE, self.metadata);
    }

    public final Map<String, Map<String, Map<String, AttributeContext>>> component1() {
        return this.configuration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DiagnosticMetadata getMetadata() {
        return this.metadata;
    }

    public final SecsV2Configuration copy(Map<String, ? extends Map<String, ? extends Map<String, AttributeContext>>> configuration, DiagnosticMetadata metadata) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new SecsV2Configuration(configuration, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecsV2Configuration)) {
            return false;
        }
        SecsV2Configuration secsV2Configuration = (SecsV2Configuration) other;
        return Intrinsics.areEqual(this.configuration, secsV2Configuration.configuration) && Intrinsics.areEqual(this.metadata, secsV2Configuration.metadata);
    }

    public final Map<String, Map<String, Map<String, AttributeContext>>> getConfiguration() {
        return this.configuration;
    }

    public final DiagnosticMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        int iHashCode = this.configuration.hashCode() * 31;
        DiagnosticMetadata diagnosticMetadata = this.metadata;
        return iHashCode + (diagnosticMetadata == null ? 0 : diagnosticMetadata.hashCode());
    }

    public String toString() {
        return "SecsV2Configuration(configuration=" + this.configuration + ", metadata=" + this.metadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
