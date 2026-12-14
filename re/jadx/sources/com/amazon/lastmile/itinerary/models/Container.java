package com.amazon.lastmile.itinerary.models;

import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.data.annotations.Entity;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes25.dex */
@Entity
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011Bs\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jq\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010.\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u00020\u0013HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018¨\u0006<"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/Container;", "", "id", "", "labelInfo", "Lcom/amazon/lastmile/itinerary/models/LabelInformation;", "location", "scannableId", "salId", ShipperContainerMessagePayload.CONTAINER_TYPE, "Lcom/amazon/lastmile/itinerary/models/ContainerType;", "isMovable", "", "color", "Lcom/amazon/lastmile/itinerary/models/ContainerColor;", "parentContainerId", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/LabelInformation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/ContainerType;ZLcom/amazon/lastmile/itinerary/models/ContainerColor;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/amazon/lastmile/itinerary/models/LabelInformation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/ContainerType;ZLcom/amazon/lastmile/itinerary/models/ContainerColor;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getLabelInfo", "()Lcom/amazon/lastmile/itinerary/models/LabelInformation;", "getLocation", "getScannableId", "getSalId", "getContainerType", "()Lcom/amazon/lastmile/itinerary/models/ContainerType;", "()Z", "getColor", "()Lcom/amazon/lastmile/itinerary/models/ContainerColor;", "getParentContainerId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$itinerary_models_public_release", "$serializer", "Companion", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Container {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ContainerColor color;
    private final ContainerType containerType;
    private final String id;
    private final boolean isMovable;
    private final LabelInformation labelInfo;
    private final String location;
    private final String parentContainerId;
    private final String salId;
    private final String scannableId;

    /* JADX INFO: compiled from: Container.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/Container$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/itinerary/models/Container;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Container> serializer() {
            return Container$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Container(int i2, String str, LabelInformation labelInformation, String str2, String str3, String str4, ContainerType containerType, boolean z2, ContainerColor containerColor, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, Container$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        if ((i2 & 2) == 0) {
            this.labelInfo = null;
        } else {
            this.labelInfo = labelInformation;
        }
        if ((i2 & 4) == 0) {
            this.location = null;
        } else {
            this.location = str2;
        }
        if ((i2 & 8) == 0) {
            this.scannableId = null;
        } else {
            this.scannableId = str3;
        }
        if ((i2 & 16) == 0) {
            this.salId = null;
        } else {
            this.salId = str4;
        }
        if ((i2 & 32) == 0) {
            this.containerType = null;
        } else {
            this.containerType = containerType;
        }
        if ((i2 & 64) == 0) {
            this.isMovable = false;
        } else {
            this.isMovable = z2;
        }
        if ((i2 & 128) == 0) {
            this.color = null;
        } else {
            this.color = containerColor;
        }
        if ((i2 & 256) == 0) {
            this.parentContainerId = null;
        } else {
            this.parentContainerId = str5;
        }
    }

    public Container(String id, LabelInformation labelInformation, String str, String str2, String str3, ContainerType containerType, boolean z2, ContainerColor containerColor, String str4) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.labelInfo = labelInformation;
        this.location = str;
        this.scannableId = str2;
        this.salId = str3;
        this.containerType = containerType;
        this.isMovable = z2;
        this.color = containerColor;
        this.parentContainerId = str4;
    }

    public /* synthetic */ Container(String str, LabelInformation labelInformation, String str2, String str3, String str4, ContainerType containerType, boolean z2, ContainerColor containerColor, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : labelInformation, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : containerType, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? null : containerColor, (i2 & 256) != 0 ? null : str5);
    }

    public static /* synthetic */ Container copy$default(Container container, String str, LabelInformation labelInformation, String str2, String str3, String str4, ContainerType containerType, boolean z2, ContainerColor containerColor, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = container.id;
        }
        if ((i2 & 2) != 0) {
            labelInformation = container.labelInfo;
        }
        if ((i2 & 4) != 0) {
            str2 = container.location;
        }
        if ((i2 & 8) != 0) {
            str3 = container.scannableId;
        }
        if ((i2 & 16) != 0) {
            str4 = container.salId;
        }
        if ((i2 & 32) != 0) {
            containerType = container.containerType;
        }
        if ((i2 & 64) != 0) {
            z2 = container.isMovable;
        }
        if ((i2 & 128) != 0) {
            containerColor = container.color;
        }
        if ((i2 & 256) != 0) {
            str5 = container.parentContainerId;
        }
        ContainerColor containerColor2 = containerColor;
        String str6 = str5;
        ContainerType containerType2 = containerType;
        boolean z3 = z2;
        String str7 = str4;
        String str8 = str2;
        return container.copy(str, labelInformation, str8, str3, str7, containerType2, z3, containerColor2, str6);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$itinerary_models_public_release(Container self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.labelInfo != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, LabelInformation$$serializer.INSTANCE, self.labelInfo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.location != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.location);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.scannableId != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.scannableId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.salId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.salId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.containerType != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, ContainerTypeSerializer.INSTANCE, self.containerType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.isMovable) {
            output.encodeBooleanElement(serialDesc, 6, self.isMovable);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.color != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, ContainerColorSerializer.INSTANCE, self.color);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.parentContainerId == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.parentContainerId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LabelInformation getLabelInfo() {
        return this.labelInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSalId() {
        return this.salId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ContainerType getContainerType() {
        return this.containerType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsMovable() {
        return this.isMovable;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ContainerColor getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getParentContainerId() {
        return this.parentContainerId;
    }

    public final Container copy(String id, LabelInformation labelInfo, String location, String scannableId, String salId, ContainerType containerType, boolean isMovable, ContainerColor color, String parentContainerId) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new Container(id, labelInfo, location, scannableId, salId, containerType, isMovable, color, parentContainerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Container)) {
            return false;
        }
        Container container = (Container) other;
        return Intrinsics.areEqual(this.id, container.id) && Intrinsics.areEqual(this.labelInfo, container.labelInfo) && Intrinsics.areEqual(this.location, container.location) && Intrinsics.areEqual(this.scannableId, container.scannableId) && Intrinsics.areEqual(this.salId, container.salId) && this.containerType == container.containerType && this.isMovable == container.isMovable && this.color == container.color && Intrinsics.areEqual(this.parentContainerId, container.parentContainerId);
    }

    public final ContainerColor getColor() {
        return this.color;
    }

    public final ContainerType getContainerType() {
        return this.containerType;
    }

    public final String getId() {
        return this.id;
    }

    public final LabelInformation getLabelInfo() {
        return this.labelInfo;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getParentContainerId() {
        return this.parentContainerId;
    }

    public final String getSalId() {
        return this.salId;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        LabelInformation labelInformation = this.labelInfo;
        int iHashCode2 = (iHashCode + (labelInformation == null ? 0 : labelInformation.hashCode())) * 31;
        String str = this.location;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.scannableId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.salId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ContainerType containerType = this.containerType;
        int iM = J$$ExternalSyntheticOutline0.m((iHashCode5 + (containerType == null ? 0 : containerType.hashCode())) * 31, 31, this.isMovable);
        ContainerColor containerColor = this.color;
        int iHashCode6 = (iM + (containerColor == null ? 0 : containerColor.hashCode())) * 31;
        String str4 = this.parentContainerId;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isMovable() {
        return this.isMovable;
    }

    public String toString() {
        String str = this.id;
        LabelInformation labelInformation = this.labelInfo;
        String str2 = this.location;
        String str3 = this.scannableId;
        String str4 = this.salId;
        ContainerType containerType = this.containerType;
        boolean z2 = this.isMovable;
        ContainerColor containerColor = this.color;
        String str5 = this.parentContainerId;
        StringBuilder sb = new StringBuilder("Container(id=");
        sb.append(str);
        sb.append(", labelInfo=");
        sb.append(labelInformation);
        sb.append(", location=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", scannableId=", str3, ", salId=");
        sb.append(str4);
        sb.append(", containerType=");
        sb.append(containerType);
        sb.append(", isMovable=");
        sb.append(z2);
        sb.append(", color=");
        sb.append(containerColor);
        sb.append(", parentContainerId=");
        return G$$ExternalSyntheticOutline0.m(sb, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
