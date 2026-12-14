package com.amazon.lastmile.mobile.network;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.network.serializers.UuidSerializer;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import java.util.UUID;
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
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Endpoint.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fBI\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\r\u0010\u001c\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u000eHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u00060\u0005j\u0002`\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u0006/"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Endpoint;", "", "name", "", "identifier", "Ljava/util/UUID;", "Lcom/amazon/lastmile/mobile/network/EndpointIdentifier;", MagicStopsDaoConstants.TABLE_STOP_ADDRESSES, "", "Lcom/amazon/lastmile/mobile/network/MultiAddress;", "secondaryIdentifier", "<init>", "(Ljava/lang/String;Ljava/util/UUID;Ljava/util/Set;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/UUID;Ljava/util/Set;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getIdentifier$annotations", "()V", "getIdentifier", "()Ljava/util/UUID;", "getAddresses", "()Ljava/util/Set;", "getSecondaryIdentifier", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$public_release", "$serializer", "Companion", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
public final /* data */ class Endpoint {
    private final Set<MultiAddress> addresses;
    private final UUID identifier;
    private final String name;
    private final String secondaryIdentifier;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Endpoint$$ExternalSyntheticLambda0(0)), null};

    /* JADX INFO: compiled from: Endpoint.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Endpoint$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/mobile/network/Endpoint;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Endpoint> serializer() {
            return Endpoint$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Endpoint(int i2, String str, UUID uuid, Set set, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (5 != (i2 & 5)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 5, Endpoint$$serializer.INSTANCE.getDescriptor());
        }
        this.name = str;
        if ((i2 & 2) == 0) {
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            this.identifier = uuidRandomUUID;
        } else {
            this.identifier = uuid;
        }
        this.addresses = set;
        if ((i2 & 8) == 0) {
            this.secondaryIdentifier = null;
        } else {
            this.secondaryIdentifier = str2;
        }
    }

    public Endpoint(String name, UUID identifier, Set<MultiAddress> addresses, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        this.name = name;
        this.identifier = identifier;
        this.addresses = addresses;
        this.secondaryIdentifier = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Endpoint(String str, UUID uuid, Set set, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            uuid = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID(...)");
        }
        this(str, uuid, set, (i2 & 8) != 0 ? null : str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new LinkedHashSetSerializer(MultiAddress$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Endpoint copy$default(Endpoint endpoint, String str, UUID uuid, Set set, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = endpoint.name;
        }
        if ((i2 & 2) != 0) {
            uuid = endpoint.identifier;
        }
        if ((i2 & 4) != 0) {
            set = endpoint.addresses;
        }
        if ((i2 & 8) != 0) {
            str2 = endpoint.secondaryIdentifier;
        }
        return endpoint.copy(str, uuid, set, str2);
    }

    @Serializable(with = UuidSerializer.class)
    public static /* synthetic */ void getIdentifier$annotations() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    @JvmStatic
    public static final /* synthetic */ void write$Self$public_release(Endpoint self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.name);
        if (output.shouldEncodeElementDefault(serialDesc, 1)) {
            output.encodeSerializableElement(serialDesc, 1, UuidSerializer.INSTANCE, self.identifier);
        } else {
            UUID uuid = self.identifier;
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            if (!Intrinsics.areEqual(uuid, uuidRandomUUID)) {
                output.encodeSerializableElement(serialDesc, 1, UuidSerializer.INSTANCE, self.identifier);
            }
        }
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.addresses);
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.secondaryIdentifier == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.secondaryIdentifier);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UUID getIdentifier() {
        return this.identifier;
    }

    public final Set<MultiAddress> component3() {
        return this.addresses;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecondaryIdentifier() {
        return this.secondaryIdentifier;
    }

    public final Endpoint copy(String name, UUID identifier, Set<MultiAddress> addresses, String secondaryIdentifier) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        return new Endpoint(name, identifier, addresses, secondaryIdentifier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Endpoint)) {
            return false;
        }
        Endpoint endpoint = (Endpoint) other;
        return Intrinsics.areEqual(this.name, endpoint.name) && Intrinsics.areEqual(this.identifier, endpoint.identifier) && Intrinsics.areEqual(this.addresses, endpoint.addresses) && Intrinsics.areEqual(this.secondaryIdentifier, endpoint.secondaryIdentifier);
    }

    public final Set<MultiAddress> getAddresses() {
        return this.addresses;
    }

    public final UUID getIdentifier() {
        return this.identifier;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSecondaryIdentifier() {
        return this.secondaryIdentifier;
    }

    public int hashCode() {
        int iM = FtsTableInfo$$ExternalSyntheticOutline0.m(this.addresses, (this.identifier.hashCode() + (this.name.hashCode() * 31)) * 31, 31);
        String str = this.secondaryIdentifier;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "Endpoint(name=" + this.name + ", identifier=" + this.identifier + ", addresses=" + this.addresses + ", secondaryIdentifier=" + this.secondaryIdentifier + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
