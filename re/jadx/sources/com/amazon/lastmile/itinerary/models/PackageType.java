package com.amazon.lastmile.itinerary.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: Package.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0018\b\u0087\u0081\u0002\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0019"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/PackageType;", "", "<init>", "(Ljava/lang/String;I)V", "BOX", "JIFFY", "POLYBAG", "VDF", "RAVIOLI", "SIOC", "CUSTOM", "LEV", "VBOD", "BAG", "FRESH_TOTE", "AMZL_TOTE", "OVERWRAP", "SMARTPAC", "RPM", "HARDLINED_ENVELOPE", "JFYMLR", "VDB", "PALLET", "UNKNOWN", "Companion", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable(with = PackageTypeSerializer.class)
public enum PackageType {
    BOX,
    JIFFY,
    POLYBAG,
    VDF,
    RAVIOLI,
    SIOC,
    CUSTOM,
    LEV,
    VBOD,
    BAG,
    FRESH_TOTE,
    AMZL_TOTE,
    OVERWRAP,
    SMARTPAC,
    RPM,
    HARDLINED_ENVELOPE,
    JFYMLR,
    VDB,
    PALLET,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Package.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/PackageType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/itinerary/models/PackageType;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PackageType> serializer() {
            return PackageTypeSerializer.INSTANCE;
        }
    }

    public static EnumEntries<PackageType> getEntries() {
        return $ENTRIES;
    }
}
