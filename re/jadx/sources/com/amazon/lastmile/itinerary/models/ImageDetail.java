package com.amazon.lastmile.itinerary.models;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: QuestionModels.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002%&B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006'"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/ImageDetail;", "Lcom/amazon/lastmile/itinerary/models/WorkflowConstructTypeData;", "imageId", "", "imageUrl", "imageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getImageId", "()Ljava/lang/String;", "getImageUrl", "getImageType", "requiresEncryption", "", "requiresConversion", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$itinerary_models_public_release", "Companion", "$serializer", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ImageDetail extends WorkflowConstructTypeData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String imageId;
    private final String imageType;
    private final String imageUrl;

    /* JADX INFO: compiled from: QuestionModels.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/ImageDetail$Companion;", "", "<init>", "()V", "create", "Lcom/amazon/lastmile/itinerary/models/ImageDetail;", "imageId", "", "imageUrl", "imageType", "serializer", "Lkotlinx/serialization/KSerializer;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0016  */
        public final ImageDetail create(String imageId, String imageUrl, String imageType) {
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            Intrinsics.checkNotNullParameter(imageType, "imageType");
            if (imageId == null) {
                imageId = imageUrl;
            } else {
                if (StringsKt__StringsKt.isBlank(imageId)) {
                    imageId = null;
                }
                if (imageId == null) {
                    imageId = imageUrl;
                }
            }
            return new ImageDetail(imageId, imageUrl, imageType);
        }

        public final KSerializer<ImageDetail> serializer() {
            return ImageDetail$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ImageDetail(int i2, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        super(i2, serializationConstructorMarker);
        if (7 != (i2 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 7, ImageDetail$$serializer.INSTANCE.getDescriptor());
        }
        this.imageId = str;
        this.imageUrl = str2;
        this.imageType = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDetail(String imageId, String imageUrl, String imageType) {
        super(null);
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        this.imageId = imageId;
        this.imageUrl = imageUrl;
        this.imageType = imageType;
    }

    public static /* synthetic */ ImageDetail copy$default(ImageDetail imageDetail, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = imageDetail.imageId;
        }
        if ((i2 & 2) != 0) {
            str2 = imageDetail.imageUrl;
        }
        if ((i2 & 4) != 0) {
            str3 = imageDetail.imageType;
        }
        return imageDetail.copy(str, str2, str3);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$itinerary_models_public_release(ImageDetail self, CompositeEncoder output, SerialDescriptor serialDesc) {
        WorkflowConstructTypeData.write$Self(self, output, serialDesc);
        output.encodeStringElement(serialDesc, 0, self.imageId);
        output.encodeStringElement(serialDesc, 1, self.imageUrl);
        output.encodeStringElement(serialDesc, 2, self.imageType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageType() {
        return this.imageType;
    }

    public final ImageDetail copy(String imageId, String imageUrl, String imageType) {
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        return new ImageDetail(imageId, imageUrl, imageType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageDetail)) {
            return false;
        }
        ImageDetail imageDetail = (ImageDetail) other;
        return Intrinsics.areEqual(this.imageId, imageDetail.imageId) && Intrinsics.areEqual(this.imageUrl, imageDetail.imageUrl) && Intrinsics.areEqual(this.imageType, imageDetail.imageType);
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final String getImageType() {
        return this.imageType;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public int hashCode() {
        return this.imageType.hashCode() + c$$ExternalSyntheticOutline0.m(this.imageId.hashCode() * 31, 31, this.imageUrl);
    }

    public final boolean requiresConversion() {
        return ImageTypes.INSTANCE.shouldConvert$itinerary_models_public_release(this.imageType);
    }

    public final boolean requiresEncryption() {
        return ImageTypes.INSTANCE.shouldEncrypt$itinerary_models_public_release(this.imageType);
    }

    public String toString() {
        String str = this.imageId;
        String str2 = this.imageUrl;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ImageDetail(imageId=", str, ", imageUrl=", str2, ", imageType="), this.imageType, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
