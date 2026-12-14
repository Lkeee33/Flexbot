package com.amazon.lastmile.itinerary.models;

import com.amazon.geo.mapsv2.util.AmazonMapsModule$$ExternalSyntheticLambda4;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: WorkflowConstructTypeData.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0087\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/PhotoAttributeType;", "", "<init>", "(Ljava/lang/String;I)V", "MAILROOM_PHOTO", "STREETVIEW_PHOTO", "ENTRANCE_PHOTO", "PARKING_PHOTO", "FRONTDESK_PHOTO", "LOCKER_PHOTO", "MGMTOFFICE_PHOTO", "FRONTDOOR_PHOTO", "DELIVERYHINT_PHOTO", "LOADINGDOCK_PHOTO", "OTHERDELIVERYLOCATION_PHOTO", "MAP_PHOTO", "HISTORICAL_DELIVERY_PHOTO", "Companion", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum PhotoAttributeType {
    MAILROOM_PHOTO,
    STREETVIEW_PHOTO,
    ENTRANCE_PHOTO,
    PARKING_PHOTO,
    FRONTDESK_PHOTO,
    LOCKER_PHOTO,
    MGMTOFFICE_PHOTO,
    FRONTDOOR_PHOTO,
    DELIVERYHINT_PHOTO,
    LOADINGDOCK_PHOTO,
    OTHERDELIVERYLOCATION_PHOTO,
    MAP_PHOTO,
    HISTORICAL_DELIVERY_PHOTO;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AmazonMapsModule$$ExternalSyntheticLambda4(4));

    /* JADX INFO: compiled from: WorkflowConstructTypeData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/PhotoAttributeType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/itinerary/models/PhotoAttributeType;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) PhotoAttributeType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<PhotoAttributeType> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.amazon.lastmile.itinerary.models.PhotoAttributeType", values(), new String[]{null, null, "BUILDING_PHOTO", null, null, null, null, null, null, null, null, null, null}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null}, null);
    }

    public static EnumEntries<PhotoAttributeType> getEntries() {
        return $ENTRIES;
    }
}
