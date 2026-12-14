package com.amazon.lastmile.itinerary.models;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkflowConstructTypeData.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bB?\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J/\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/GuidancePhotoAttribute;", "", "attributeType", "", "reasonCode", "photoIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAttributeType", "()Ljava/lang/String;", "getReasonCode", "getPhotoIds", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$itinerary_models_public_release", "$serializer", "Companion", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GuidancePhotoAttribute {
    private final String attributeType;
    private final List<String> photoIds;
    private final String reasonCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new QuestionMetaData$$ExternalSyntheticLambda5(1))};

    /* JADX INFO: compiled from: WorkflowConstructTypeData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/GuidancePhotoAttribute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/itinerary/models/GuidancePhotoAttribute;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<GuidancePhotoAttribute> serializer() {
            return GuidancePhotoAttribute$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GuidancePhotoAttribute(int i2, String str, String str2, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, GuidancePhotoAttribute$$serializer.INSTANCE.getDescriptor());
        }
        this.attributeType = str;
        this.reasonCode = str2;
        this.photoIds = list;
    }

    public GuidancePhotoAttribute(String attributeType, String str, List<String> photoIds) {
        Intrinsics.checkNotNullParameter(attributeType, "attributeType");
        Intrinsics.checkNotNullParameter(photoIds, "photoIds");
        this.attributeType = attributeType;
        this.reasonCode = str;
        this.photoIds = photoIds;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuidancePhotoAttribute copy$default(GuidancePhotoAttribute guidancePhotoAttribute, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = guidancePhotoAttribute.attributeType;
        }
        if ((i2 & 2) != 0) {
            str2 = guidancePhotoAttribute.reasonCode;
        }
        if ((i2 & 4) != 0) {
            list = guidancePhotoAttribute.photoIds;
        }
        return guidancePhotoAttribute.copy(str, str2, list);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$itinerary_models_public_release(GuidancePhotoAttribute self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.attributeType);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.reasonCode);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.photoIds);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttributeType() {
        return this.attributeType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final List<String> component3() {
        return this.photoIds;
    }

    public final GuidancePhotoAttribute copy(String attributeType, String reasonCode, List<String> photoIds) {
        Intrinsics.checkNotNullParameter(attributeType, "attributeType");
        Intrinsics.checkNotNullParameter(photoIds, "photoIds");
        return new GuidancePhotoAttribute(attributeType, reasonCode, photoIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuidancePhotoAttribute)) {
            return false;
        }
        GuidancePhotoAttribute guidancePhotoAttribute = (GuidancePhotoAttribute) other;
        return Intrinsics.areEqual(this.attributeType, guidancePhotoAttribute.attributeType) && Intrinsics.areEqual(this.reasonCode, guidancePhotoAttribute.reasonCode) && Intrinsics.areEqual(this.photoIds, guidancePhotoAttribute.photoIds);
    }

    public final String getAttributeType() {
        return this.attributeType;
    }

    public final List<String> getPhotoIds() {
        return this.photoIds;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public int hashCode() {
        int iHashCode = this.attributeType.hashCode() * 31;
        String str = this.reasonCode;
        return this.photoIds.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.attributeType;
        String str2 = this.reasonCode;
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("GuidancePhotoAttribute(attributeType=", str, ", reasonCode=", str2, ", photoIds="), this.photoIds, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
