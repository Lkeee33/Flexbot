package com.amazon.lastmile.polaroid.models;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.itinerary.models.PhotoAttributeType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.RawSource;

/* JADX INFO: compiled from: PolaroidPhoto.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u001e\u0010\u0007\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J&\u0010\u0018\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013JN\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062 \b\u0002\u0010\u0007\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u0007\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidPhoto;", "", "id", "", "addressId", "type", "Lcom/amazon/lastmile/itinerary/models/PhotoAttributeType;", "source", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlinx/io/RawSource;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/PhotoAttributeType;Lkotlin/jvm/functions/Function1;)V", "getId", "()Ljava/lang/String;", "getAddressId", "getType", "()Lcom/amazon/lastmile/itinerary/models/PhotoAttributeType;", "getSource", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/PhotoAttributeType;Lkotlin/jvm/functions/Function1;)Lcom/amazon/lastmile/polaroid/models/PolaroidPhoto;", "equals", "", "other", "hashCode", "", "toString", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PolaroidPhoto {
    public static final int $stable = 8;
    private final String addressId;
    private final String id;
    private final Function1<Continuation<? super RawSource>, Object> source;
    private final PhotoAttributeType type;

    /* JADX WARN: Multi-variable type inference failed */
    public PolaroidPhoto(String id, String addressId, PhotoAttributeType type, Function1<? super Continuation<? super RawSource>, ? extends Object> source) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(source, "source");
        this.id = id;
        this.addressId = addressId;
        this.type = type;
        this.source = source;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PolaroidPhoto copy$default(PolaroidPhoto polaroidPhoto, String str, String str2, PhotoAttributeType photoAttributeType, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = polaroidPhoto.id;
        }
        if ((i2 & 2) != 0) {
            str2 = polaroidPhoto.addressId;
        }
        if ((i2 & 4) != 0) {
            photoAttributeType = polaroidPhoto.type;
        }
        if ((i2 & 8) != 0) {
            function1 = polaroidPhoto.source;
        }
        return polaroidPhoto.copy(str, str2, photoAttributeType, function1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PhotoAttributeType getType() {
        return this.type;
    }

    public final Function1<Continuation<? super RawSource>, Object> component4() {
        return this.source;
    }

    public final PolaroidPhoto copy(String id, String addressId, PhotoAttributeType type, Function1<? super Continuation<? super RawSource>, ? extends Object> source) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(source, "source");
        return new PolaroidPhoto(id, addressId, type, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PolaroidPhoto)) {
            return false;
        }
        PolaroidPhoto polaroidPhoto = (PolaroidPhoto) other;
        return Intrinsics.areEqual(this.id, polaroidPhoto.id) && Intrinsics.areEqual(this.addressId, polaroidPhoto.addressId) && this.type == polaroidPhoto.type && Intrinsics.areEqual(this.source, polaroidPhoto.source);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getId() {
        return this.id;
    }

    public final Function1<Continuation<? super RawSource>, Object> getSource() {
        return this.source;
    }

    public final PhotoAttributeType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.source.hashCode() + ((this.type.hashCode() + c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.addressId)) * 31);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.addressId;
        PhotoAttributeType photoAttributeType = this.type;
        Function1<Continuation<? super RawSource>, Object> function1 = this.source;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PolaroidPhoto(id=", str, ", addressId=", str2, ", type=");
        sbM.append(photoAttributeType);
        sbM.append(", source=");
        sbM.append(function1);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
