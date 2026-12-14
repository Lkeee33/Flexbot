package com.amazon.lastmile.routepause.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TedpRoutePauseEnforcement.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/lastmile/routepause/models/TedpRoutePauseEnforcement;", "", "enforcement", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;", "<init>", "(Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEnforcement", "()Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$route_pause_business_public_release", "$serializer", "Companion", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TedpRoutePauseEnforcement {
    private final RoutePauseEnforcement enforcement;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: TedpRoutePauseEnforcement.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/routepause/models/TedpRoutePauseEnforcement$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/routepause/models/TedpRoutePauseEnforcement;", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TedpRoutePauseEnforcement> serializer() {
            return TedpRoutePauseEnforcement$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TedpRoutePauseEnforcement() {
        this((RoutePauseEnforcement) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public /* synthetic */ TedpRoutePauseEnforcement(int i2, RoutePauseEnforcement routePauseEnforcement, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i2 & 1) == 0) {
            this.enforcement = null;
        } else {
            this.enforcement = routePauseEnforcement;
        }
    }

    public TedpRoutePauseEnforcement(RoutePauseEnforcement routePauseEnforcement) {
        this.enforcement = routePauseEnforcement;
    }

    public /* synthetic */ TedpRoutePauseEnforcement(RoutePauseEnforcement routePauseEnforcement, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : routePauseEnforcement);
    }

    public static /* synthetic */ TedpRoutePauseEnforcement copy$default(TedpRoutePauseEnforcement tedpRoutePauseEnforcement, RoutePauseEnforcement routePauseEnforcement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            routePauseEnforcement = tedpRoutePauseEnforcement.enforcement;
        }
        return tedpRoutePauseEnforcement.copy(routePauseEnforcement);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$route_pause_business_public_release(TedpRoutePauseEnforcement self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (!output.shouldEncodeElementDefault(serialDesc, 0) && self.enforcement == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 0, RoutePauseEnforcement$$serializer.INSTANCE, self.enforcement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RoutePauseEnforcement getEnforcement() {
        return this.enforcement;
    }

    public final TedpRoutePauseEnforcement copy(RoutePauseEnforcement enforcement) {
        return new TedpRoutePauseEnforcement(enforcement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TedpRoutePauseEnforcement) && Intrinsics.areEqual(this.enforcement, ((TedpRoutePauseEnforcement) other).enforcement);
    }

    public final RoutePauseEnforcement getEnforcement() {
        return this.enforcement;
    }

    public int hashCode() {
        RoutePauseEnforcement routePauseEnforcement = this.enforcement;
        if (routePauseEnforcement == null) {
            return 0;
        }
        return routePauseEnforcement.hashCode();
    }

    public String toString() {
        return "TedpRoutePauseEnforcement(enforcement=" + this.enforcement + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
