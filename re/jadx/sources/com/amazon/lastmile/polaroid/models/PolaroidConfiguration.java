package com.amazon.lastmile.polaroid.models;

import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.itinerary.models.PhotoAttributeType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmProtoSerialization$$ExternalSyntheticLambda2;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PolaroidConfiguration.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidConfiguration;", "", "allowedPhotoAttributeTypes", "", "Lcom/amazon/lastmile/itinerary/models/PhotoAttributeType;", "verticalGallery", "", "displayTabs", "cacheSizeInBytes", "", "concurrentFetches", "", "<init>", "(Ljava/util/Set;ZZJI)V", "getAllowedPhotoAttributeTypes", "()Ljava/util/Set;", "getVerticalGallery", "()Z", "getDisplayTabs", "getCacheSizeInBytes", "()J", "getConcurrentFetches", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "polaroid-shared-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PolaroidConfiguration {
    public static final int $stable = 8;
    private final Set<PhotoAttributeType> allowedPhotoAttributeTypes;
    private final long cacheSizeInBytes;
    private final int concurrentFetches;
    private final boolean displayTabs;
    private final boolean verticalGallery;

    /* JADX WARN: Multi-variable type inference failed */
    public PolaroidConfiguration(Set<? extends PhotoAttributeType> allowedPhotoAttributeTypes, boolean z2, boolean z3, long j2, int i2) {
        Intrinsics.checkNotNullParameter(allowedPhotoAttributeTypes, "allowedPhotoAttributeTypes");
        this.allowedPhotoAttributeTypes = allowedPhotoAttributeTypes;
        this.verticalGallery = z2;
        this.displayTabs = z3;
        this.cacheSizeInBytes = j2;
        this.concurrentFetches = i2;
    }

    public /* synthetic */ PolaroidConfiguration(Set set, boolean z2, boolean z3, long j2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, z2, z3, (i3 & 8) != 0 ? 52428800L : j2, (i3 & 16) != 0 ? 4 : i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PolaroidConfiguration copy$default(PolaroidConfiguration polaroidConfiguration, Set set, boolean z2, boolean z3, long j2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            set = polaroidConfiguration.allowedPhotoAttributeTypes;
        }
        if ((i3 & 2) != 0) {
            z2 = polaroidConfiguration.verticalGallery;
        }
        if ((i3 & 4) != 0) {
            z3 = polaroidConfiguration.displayTabs;
        }
        if ((i3 & 8) != 0) {
            j2 = polaroidConfiguration.cacheSizeInBytes;
        }
        if ((i3 & 16) != 0) {
            i2 = polaroidConfiguration.concurrentFetches;
        }
        int i4 = i2;
        boolean z4 = z3;
        return polaroidConfiguration.copy(set, z2, z4, j2, i4);
    }

    public final Set<PhotoAttributeType> component1() {
        return this.allowedPhotoAttributeTypes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getVerticalGallery() {
        return this.verticalGallery;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDisplayTabs() {
        return this.displayTabs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCacheSizeInBytes() {
        return this.cacheSizeInBytes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getConcurrentFetches() {
        return this.concurrentFetches;
    }

    public final PolaroidConfiguration copy(Set<? extends PhotoAttributeType> allowedPhotoAttributeTypes, boolean verticalGallery, boolean displayTabs, long cacheSizeInBytes, int concurrentFetches) {
        Intrinsics.checkNotNullParameter(allowedPhotoAttributeTypes, "allowedPhotoAttributeTypes");
        return new PolaroidConfiguration(allowedPhotoAttributeTypes, verticalGallery, displayTabs, cacheSizeInBytes, concurrentFetches);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PolaroidConfiguration)) {
            return false;
        }
        PolaroidConfiguration polaroidConfiguration = (PolaroidConfiguration) other;
        return Intrinsics.areEqual(this.allowedPhotoAttributeTypes, polaroidConfiguration.allowedPhotoAttributeTypes) && this.verticalGallery == polaroidConfiguration.verticalGallery && this.displayTabs == polaroidConfiguration.displayTabs && this.cacheSizeInBytes == polaroidConfiguration.cacheSizeInBytes && this.concurrentFetches == polaroidConfiguration.concurrentFetches;
    }

    public final Set<PhotoAttributeType> getAllowedPhotoAttributeTypes() {
        return this.allowedPhotoAttributeTypes;
    }

    public final long getCacheSizeInBytes() {
        return this.cacheSizeInBytes;
    }

    public final int getConcurrentFetches() {
        return this.concurrentFetches;
    }

    public final boolean getDisplayTabs() {
        return this.displayTabs;
    }

    public final boolean getVerticalGallery() {
        return this.verticalGallery;
    }

    public int hashCode() {
        return Integer.hashCode(this.concurrentFetches) + F$$ExternalSyntheticOutline1.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(this.allowedPhotoAttributeTypes.hashCode() * 31, 31, this.verticalGallery), 31, this.displayTabs), 31, this.cacheSizeInBytes);
    }

    public String toString() {
        Set<PhotoAttributeType> set = this.allowedPhotoAttributeTypes;
        boolean z2 = this.verticalGallery;
        boolean z3 = this.displayTabs;
        long j2 = this.cacheSizeInBytes;
        int i2 = this.concurrentFetches;
        StringBuilder sb = new StringBuilder("PolaroidConfiguration(allowedPhotoAttributeTypes=");
        sb.append(set);
        sb.append(", verticalGallery=");
        sb.append(z2);
        sb.append(", displayTabs=");
        sb.append(z3);
        sb.append(", cacheSizeInBytes=");
        sb.append(j2);
        return AesGcmProtoSerialization$$ExternalSyntheticLambda2.m(sb, ", concurrentFetches=", i2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
