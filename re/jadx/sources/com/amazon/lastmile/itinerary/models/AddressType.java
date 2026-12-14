package com.amazon.lastmile.itinerary.models;

import com.amazon.feedback.models.LoopConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: Address.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/AddressType;", "", "<init>", "(Ljava/lang/String;I)V", "LOCKER", "RESIDENTIAL", LoopConstants.COMMERCIAL, "UNKNOWN", "Companion", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable(with = AddressTypeSerializer.class)
public enum AddressType {
    LOCKER,
    RESIDENTIAL,
    COMMERCIAL,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Address.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/AddressType$Companion;", "", "<init>", "()V", "getValue", "Lcom/amazon/lastmile/itinerary/models/AddressType;", "name", "", "serializer", "Lkotlinx/serialization/KSerializer;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AddressType getValue(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            try {
                return AddressType.valueOf(name);
            } catch (IllegalArgumentException unused) {
                return AddressType.UNKNOWN;
            }
        }

        public final KSerializer<AddressType> serializer() {
            return AddressTypeSerializer.INSTANCE;
        }
    }

    public static EnumEntries<AddressType> getEntries() {
        return $ENTRIES;
    }
}
