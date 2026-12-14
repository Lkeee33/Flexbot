package com.amazon.lastmile.mobile.network;

import a.D$$ExternalSyntheticOutline0;
import androidx.activity.ImmLeaksCleaner$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.texmexconfig.models.Constants;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.ByteArraySerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import s.d0$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: Advertisement.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J=\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\rHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Advertisement;", "", Constants.TEXMEX_ENDPOINT_KEY_PREFIX, "Lcom/amazon/lastmile/mobile/network/Endpoint;", "metadata", "", "", "certificateChain", "", "", "<init>", "(Lcom/amazon/lastmile/mobile/network/Endpoint;Ljava/util/Map;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/amazon/lastmile/mobile/network/Endpoint;Ljava/util/Map;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEndpoint", "()Lcom/amazon/lastmile/mobile/network/Endpoint;", "getMetadata", "()Ljava/util/Map;", "getCertificateChain", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$public_release", "$serializer", "Companion", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class Advertisement {
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<byte[]> certificateChain;
    private final Endpoint endpoint;
    private final Map<String, String> metadata;

    /* JADX INFO: compiled from: Advertisement.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Advertisement$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/mobile/network/Advertisement;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Advertisement> serializer() {
            return Advertisement$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new d0$$ExternalSyntheticLambda2(3)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new ImmLeaksCleaner$$ExternalSyntheticLambda0(4))};
    }

    public /* synthetic */ Advertisement(int i2, Endpoint endpoint, Map map, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, Advertisement$$serializer.INSTANCE.getDescriptor());
        }
        this.endpoint = endpoint;
        if ((i2 & 2) == 0) {
            this.metadata = null;
        } else {
            this.metadata = map;
        }
        if ((i2 & 4) == 0) {
            this.certificateChain = null;
        } else {
            this.certificateChain = list;
        }
    }

    public Advertisement(Endpoint endpoint, Map<String, String> map, List<byte[]> list) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.endpoint = endpoint;
        this.metadata = map;
        this.certificateChain = list;
    }

    public /* synthetic */ Advertisement(Endpoint endpoint, Map map, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(endpoint, (i2 & 2) != 0 ? null : map, (i2 & 4) != 0 ? null : list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new LinkedHashMapSerializer(stringSerializer, stringSerializer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(ByteArraySerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Advertisement copy$default(Advertisement advertisement, Endpoint endpoint, Map map, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            endpoint = advertisement.endpoint;
        }
        if ((i2 & 2) != 0) {
            map = advertisement.metadata;
        }
        if ((i2 & 4) != 0) {
            list = advertisement.certificateChain;
        }
        return advertisement.copy(endpoint, map, list);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$public_release(Advertisement self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, Endpoint$$serializer.INSTANCE, self.endpoint);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.metadata != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.metadata);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.certificateChain == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.certificateChain);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Endpoint getEndpoint() {
        return this.endpoint;
    }

    public final Map<String, String> component2() {
        return this.metadata;
    }

    public final List<byte[]> component3() {
        return this.certificateChain;
    }

    public final Advertisement copy(Endpoint endpoint, Map<String, String> metadata, List<byte[]> certificateChain) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        return new Advertisement(endpoint, metadata, certificateChain);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Advertisement)) {
            return false;
        }
        Advertisement advertisement = (Advertisement) other;
        return Intrinsics.areEqual(this.endpoint, advertisement.endpoint) && Intrinsics.areEqual(this.metadata, advertisement.metadata) && Intrinsics.areEqual(this.certificateChain, advertisement.certificateChain);
    }

    public final List<byte[]> getCertificateChain() {
        return this.certificateChain;
    }

    public final Endpoint getEndpoint() {
        return this.endpoint;
    }

    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        int iHashCode = this.endpoint.hashCode() * 31;
        Map<String, String> map = this.metadata;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<byte[]> list = this.certificateChain;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        Endpoint endpoint = this.endpoint;
        Map<String, String> map = this.metadata;
        List<byte[]> list = this.certificateChain;
        StringBuilder sb = new StringBuilder("Advertisement(endpoint=");
        sb.append(endpoint);
        sb.append(", metadata=");
        sb.append(map);
        sb.append(", certificateChain=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
