package com.amazon.lastmile.polaroid.models;

import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.lastmile.mobile.analytics.Event;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: PolaroidEvent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidEvent;", "", "PolaroidDownloadUrl", "PolaroidCacheSize", "PolaroidPhotoDisplayed", "PolaroidPhotoSelected", "SourceType", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidCacheSize;", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidDownloadUrl;", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidPhotoDisplayed;", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidPhotoSelected;", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PolaroidEvent {

    /* JADX INFO: compiled from: PolaroidEvent.kt */
    @StabilityInferred(parameters = 1)
    @Event
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J'\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018¨\u0006,"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidCacheSize;", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent;", "cacheSize", "", "atCapacity", "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "", "<init>", "(JZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCacheSize$annotations", "()V", "getCacheSize", "()J", "getAtCapacity$annotations", "getAtCapacity", "()Z", "getEventType$annotations", "getEventType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$polaroid_shared_public_release", "$serializer", "Companion", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PolaroidCacheSize implements PolaroidEvent {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean atCapacity;
        private final long cacheSize;
        private final String eventType;

        /* JADX INFO: compiled from: PolaroidEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidCacheSize$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidCacheSize;", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<PolaroidCacheSize> serializer() {
                return PolaroidEvent$PolaroidCacheSize$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ PolaroidCacheSize(int i2, long j2, boolean z2, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i2 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i2, 3, PolaroidEvent$PolaroidCacheSize$$serializer.INSTANCE.getDescriptor());
            }
            this.cacheSize = j2;
            this.atCapacity = z2;
            if ((i2 & 4) == 0) {
                this.eventType = "polaroid_cache_size";
            } else {
                this.eventType = str;
            }
        }

        public PolaroidCacheSize(long j2, boolean z2, String eventType) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            this.cacheSize = j2;
            this.atCapacity = z2;
            this.eventType = eventType;
        }

        public /* synthetic */ PolaroidCacheSize(long j2, boolean z2, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j2, z2, (i2 & 4) != 0 ? "polaroid_cache_size" : str);
        }

        public static /* synthetic */ PolaroidCacheSize copy$default(PolaroidCacheSize polaroidCacheSize, long j2, boolean z2, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = polaroidCacheSize.cacheSize;
            }
            if ((i2 & 2) != 0) {
                z2 = polaroidCacheSize.atCapacity;
            }
            if ((i2 & 4) != 0) {
                str = polaroidCacheSize.eventType;
            }
            return polaroidCacheSize.copy(j2, z2, str);
        }

        public static /* synthetic */ void getAtCapacity$annotations() {
        }

        public static /* synthetic */ void getCacheSize$annotations() {
        }

        public static /* synthetic */ void getEventType$annotations() {
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$polaroid_shared_public_release(PolaroidCacheSize self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.cacheSize);
            output.encodeBooleanElement(serialDesc, 1, self.atCapacity);
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.eventType, "polaroid_cache_size")) {
                return;
            }
            output.encodeStringElement(serialDesc, 2, self.eventType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getCacheSize() {
            return this.cacheSize;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAtCapacity() {
            return this.atCapacity;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEventType() {
            return this.eventType;
        }

        public final PolaroidCacheSize copy(long cacheSize, boolean atCapacity, String eventType) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            return new PolaroidCacheSize(cacheSize, atCapacity, eventType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PolaroidCacheSize)) {
                return false;
            }
            PolaroidCacheSize polaroidCacheSize = (PolaroidCacheSize) other;
            return this.cacheSize == polaroidCacheSize.cacheSize && this.atCapacity == polaroidCacheSize.atCapacity && Intrinsics.areEqual(this.eventType, polaroidCacheSize.eventType);
        }

        public final boolean getAtCapacity() {
            return this.atCapacity;
        }

        public final long getCacheSize() {
            return this.cacheSize;
        }

        public final String getEventType() {
            return this.eventType;
        }

        public int hashCode() {
            return this.eventType.hashCode() + J$$ExternalSyntheticOutline0.m(Long.hashCode(this.cacheSize) * 31, 31, this.atCapacity);
        }

        public String toString() {
            long j2 = this.cacheSize;
            boolean z2 = this.atCapacity;
            String str = this.eventType;
            StringBuilder sb = new StringBuilder("PolaroidCacheSize(cacheSize=");
            sb.append(j2);
            sb.append(", atCapacity=");
            sb.append(z2);
            return MetricSchema$$ExternalSyntheticOutline1.m(sb, ", eventType=", str, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PolaroidEvent.kt */
    @StabilityInferred(parameters = 1)
    @Event
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J;\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020\fHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013¨\u00062"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidDownloadUrl;", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent;", "addressId", "", "imageId", "photoAttributeType", "success", "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAddressId$annotations", "()V", "getAddressId", "()Ljava/lang/String;", "getImageId$annotations", "getImageId", "getPhotoAttributeType$annotations", "getPhotoAttributeType", "getSuccess$annotations", "getSuccess", "()Z", "getEventType$annotations", "getEventType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$polaroid_shared_public_release", "$serializer", "Companion", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PolaroidDownloadUrl implements PolaroidEvent {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String addressId;
        private final String eventType;
        private final String imageId;
        private final String photoAttributeType;
        private final boolean success;

        /* JADX INFO: compiled from: PolaroidEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidDownloadUrl$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidDownloadUrl;", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<PolaroidDownloadUrl> serializer() {
                return PolaroidEvent$PolaroidDownloadUrl$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ PolaroidDownloadUrl(int i2, String str, String str2, String str3, boolean z2, String str4, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (i2 & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i2, 15, PolaroidEvent$PolaroidDownloadUrl$$serializer.INSTANCE.getDescriptor());
            }
            this.addressId = str;
            this.imageId = str2;
            this.photoAttributeType = str3;
            this.success = z2;
            if ((i2 & 16) == 0) {
                this.eventType = "polaroid_download_url";
            } else {
                this.eventType = str4;
            }
        }

        public PolaroidDownloadUrl(String addressId, String imageId, String photoAttributeType, boolean z2, String eventType) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            this.addressId = addressId;
            this.imageId = imageId;
            this.photoAttributeType = photoAttributeType;
            this.success = z2;
            this.eventType = eventType;
        }

        public /* synthetic */ PolaroidDownloadUrl(String str, String str2, String str3, boolean z2, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, z2, (i2 & 16) != 0 ? "polaroid_download_url" : str4);
        }

        public static /* synthetic */ PolaroidDownloadUrl copy$default(PolaroidDownloadUrl polaroidDownloadUrl, String str, String str2, String str3, boolean z2, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = polaroidDownloadUrl.addressId;
            }
            if ((i2 & 2) != 0) {
                str2 = polaroidDownloadUrl.imageId;
            }
            if ((i2 & 4) != 0) {
                str3 = polaroidDownloadUrl.photoAttributeType;
            }
            if ((i2 & 8) != 0) {
                z2 = polaroidDownloadUrl.success;
            }
            if ((i2 & 16) != 0) {
                str4 = polaroidDownloadUrl.eventType;
            }
            String str5 = str4;
            String str6 = str3;
            return polaroidDownloadUrl.copy(str, str2, str6, z2, str5);
        }

        public static /* synthetic */ void getAddressId$annotations() {
        }

        public static /* synthetic */ void getEventType$annotations() {
        }

        public static /* synthetic */ void getImageId$annotations() {
        }

        public static /* synthetic */ void getPhotoAttributeType$annotations() {
        }

        public static /* synthetic */ void getSuccess$annotations() {
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$polaroid_shared_public_release(PolaroidDownloadUrl self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.addressId);
            output.encodeStringElement(serialDesc, 1, self.imageId);
            output.encodeStringElement(serialDesc, 2, self.photoAttributeType);
            output.encodeBooleanElement(serialDesc, 3, self.success);
            if (!output.shouldEncodeElementDefault(serialDesc, 4) && Intrinsics.areEqual(self.eventType, "polaroid_download_url")) {
                return;
            }
            output.encodeStringElement(serialDesc, 4, self.eventType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImageId() {
            return this.imageId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPhotoAttributeType() {
            return this.photoAttributeType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getEventType() {
            return this.eventType;
        }

        public final PolaroidDownloadUrl copy(String addressId, String imageId, String photoAttributeType, boolean success, String eventType) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            return new PolaroidDownloadUrl(addressId, imageId, photoAttributeType, success, eventType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PolaroidDownloadUrl)) {
                return false;
            }
            PolaroidDownloadUrl polaroidDownloadUrl = (PolaroidDownloadUrl) other;
            return Intrinsics.areEqual(this.addressId, polaroidDownloadUrl.addressId) && Intrinsics.areEqual(this.imageId, polaroidDownloadUrl.imageId) && Intrinsics.areEqual(this.photoAttributeType, polaroidDownloadUrl.photoAttributeType) && this.success == polaroidDownloadUrl.success && Intrinsics.areEqual(this.eventType, polaroidDownloadUrl.eventType);
        }

        public final String getAddressId() {
            return this.addressId;
        }

        public final String getEventType() {
            return this.eventType;
        }

        public final String getImageId() {
            return this.imageId;
        }

        public final String getPhotoAttributeType() {
            return this.photoAttributeType;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            return this.eventType.hashCode() + J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.addressId.hashCode() * 31, 31, this.imageId), 31, this.photoAttributeType), 31, this.success);
        }

        public String toString() {
            String str = this.addressId;
            String str2 = this.imageId;
            String str3 = this.photoAttributeType;
            boolean z2 = this.success;
            String str4 = this.eventType;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PolaroidDownloadUrl(addressId=", str, ", imageId=", str2, ", photoAttributeType=");
            Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str3, ", success=", ", eventType=", sbM, z2);
            return G$$ExternalSyntheticOutline0.m(sbM, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PolaroidEvent.kt */
    @StabilityInferred(parameters = 1)
    @Event
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002/0B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012¨\u00061"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidPhotoDisplayed;", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent;", "addressId", "", "imageId", "sourceType", "photoAttributeType", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAddressId$annotations", "()V", "getAddressId", "()Ljava/lang/String;", "getImageId$annotations", "getImageId", "getSourceType$annotations", "getSourceType", "getPhotoAttributeType$annotations", "getPhotoAttributeType", "getEventType$annotations", "getEventType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$polaroid_shared_public_release", "$serializer", "Companion", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PolaroidPhotoDisplayed implements PolaroidEvent {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String addressId;
        private final String eventType;
        private final String imageId;
        private final String photoAttributeType;
        private final String sourceType;

        /* JADX INFO: compiled from: PolaroidEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidPhotoDisplayed$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidPhotoDisplayed;", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<PolaroidPhotoDisplayed> serializer() {
                return PolaroidEvent$PolaroidPhotoDisplayed$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ PolaroidPhotoDisplayed(int i2, String str, String str2, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (i2 & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i2, 15, PolaroidEvent$PolaroidPhotoDisplayed$$serializer.INSTANCE.getDescriptor());
            }
            this.addressId = str;
            this.imageId = str2;
            this.sourceType = str3;
            this.photoAttributeType = str4;
            if ((i2 & 16) == 0) {
                this.eventType = "polaroid_photo_displayed";
            } else {
                this.eventType = str5;
            }
        }

        public PolaroidPhotoDisplayed(String addressId, String imageId, String sourceType, String photoAttributeType, String eventType) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            this.addressId = addressId;
            this.imageId = imageId;
            this.sourceType = sourceType;
            this.photoAttributeType = photoAttributeType;
            this.eventType = eventType;
        }

        public /* synthetic */ PolaroidPhotoDisplayed(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i2 & 16) != 0 ? "polaroid_photo_displayed" : str5);
        }

        public static /* synthetic */ PolaroidPhotoDisplayed copy$default(PolaroidPhotoDisplayed polaroidPhotoDisplayed, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = polaroidPhotoDisplayed.addressId;
            }
            if ((i2 & 2) != 0) {
                str2 = polaroidPhotoDisplayed.imageId;
            }
            if ((i2 & 4) != 0) {
                str3 = polaroidPhotoDisplayed.sourceType;
            }
            if ((i2 & 8) != 0) {
                str4 = polaroidPhotoDisplayed.photoAttributeType;
            }
            if ((i2 & 16) != 0) {
                str5 = polaroidPhotoDisplayed.eventType;
            }
            String str6 = str5;
            String str7 = str3;
            return polaroidPhotoDisplayed.copy(str, str2, str7, str4, str6);
        }

        public static /* synthetic */ void getAddressId$annotations() {
        }

        public static /* synthetic */ void getEventType$annotations() {
        }

        public static /* synthetic */ void getImageId$annotations() {
        }

        public static /* synthetic */ void getPhotoAttributeType$annotations() {
        }

        public static /* synthetic */ void getSourceType$annotations() {
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$polaroid_shared_public_release(PolaroidPhotoDisplayed self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.addressId);
            output.encodeStringElement(serialDesc, 1, self.imageId);
            output.encodeStringElement(serialDesc, 2, self.sourceType);
            output.encodeStringElement(serialDesc, 3, self.photoAttributeType);
            if (!output.shouldEncodeElementDefault(serialDesc, 4) && Intrinsics.areEqual(self.eventType, "polaroid_photo_displayed")) {
                return;
            }
            output.encodeStringElement(serialDesc, 4, self.eventType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImageId() {
            return this.imageId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSourceType() {
            return this.sourceType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPhotoAttributeType() {
            return this.photoAttributeType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getEventType() {
            return this.eventType;
        }

        public final PolaroidPhotoDisplayed copy(String addressId, String imageId, String sourceType, String photoAttributeType, String eventType) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            return new PolaroidPhotoDisplayed(addressId, imageId, sourceType, photoAttributeType, eventType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PolaroidPhotoDisplayed)) {
                return false;
            }
            PolaroidPhotoDisplayed polaroidPhotoDisplayed = (PolaroidPhotoDisplayed) other;
            return Intrinsics.areEqual(this.addressId, polaroidPhotoDisplayed.addressId) && Intrinsics.areEqual(this.imageId, polaroidPhotoDisplayed.imageId) && Intrinsics.areEqual(this.sourceType, polaroidPhotoDisplayed.sourceType) && Intrinsics.areEqual(this.photoAttributeType, polaroidPhotoDisplayed.photoAttributeType) && Intrinsics.areEqual(this.eventType, polaroidPhotoDisplayed.eventType);
        }

        public final String getAddressId() {
            return this.addressId;
        }

        public final String getEventType() {
            return this.eventType;
        }

        public final String getImageId() {
            return this.imageId;
        }

        public final String getPhotoAttributeType() {
            return this.photoAttributeType;
        }

        public final String getSourceType() {
            return this.sourceType;
        }

        public int hashCode() {
            return this.eventType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.addressId.hashCode() * 31, 31, this.imageId), 31, this.sourceType), 31, this.photoAttributeType);
        }

        public String toString() {
            String str = this.addressId;
            String str2 = this.imageId;
            String str3 = this.sourceType;
            String str4 = this.photoAttributeType;
            String str5 = this.eventType;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PolaroidPhotoDisplayed(addressId=", str, ", imageId=", str2, ", sourceType=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", photoAttributeType=", str4, ", eventType=");
            return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PolaroidEvent.kt */
    @StabilityInferred(parameters = 1)
    @Event
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002/0B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012¨\u00061"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidPhotoSelected;", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent;", "addressId", "", "sourceType", "photoAttributeType", "imageId", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAddressId$annotations", "()V", "getAddressId", "()Ljava/lang/String;", "getSourceType$annotations", "getSourceType", "getPhotoAttributeType$annotations", "getPhotoAttributeType", "getImageId$annotations", "getImageId", "getEventType$annotations", "getEventType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$polaroid_shared_public_release", "$serializer", "Companion", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PolaroidPhotoSelected implements PolaroidEvent {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String addressId;
        private final String eventType;
        private final String imageId;
        private final String photoAttributeType;
        private final String sourceType;

        /* JADX INFO: compiled from: PolaroidEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidPhotoSelected$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$PolaroidPhotoSelected;", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<PolaroidPhotoSelected> serializer() {
                return PolaroidEvent$PolaroidPhotoSelected$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ PolaroidPhotoSelected(int i2, String str, String str2, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (i2 & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i2, 15, PolaroidEvent$PolaroidPhotoSelected$$serializer.INSTANCE.getDescriptor());
            }
            this.addressId = str;
            this.sourceType = str2;
            this.photoAttributeType = str3;
            this.imageId = str4;
            if ((i2 & 16) == 0) {
                this.eventType = "polaroid_photo_selected";
            } else {
                this.eventType = str5;
            }
        }

        public PolaroidPhotoSelected(String addressId, String sourceType, String photoAttributeType, String imageId, String eventType) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            this.addressId = addressId;
            this.sourceType = sourceType;
            this.photoAttributeType = photoAttributeType;
            this.imageId = imageId;
            this.eventType = eventType;
        }

        public /* synthetic */ PolaroidPhotoSelected(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i2 & 16) != 0 ? "polaroid_photo_selected" : str5);
        }

        public static /* synthetic */ PolaroidPhotoSelected copy$default(PolaroidPhotoSelected polaroidPhotoSelected, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = polaroidPhotoSelected.addressId;
            }
            if ((i2 & 2) != 0) {
                str2 = polaroidPhotoSelected.sourceType;
            }
            if ((i2 & 4) != 0) {
                str3 = polaroidPhotoSelected.photoAttributeType;
            }
            if ((i2 & 8) != 0) {
                str4 = polaroidPhotoSelected.imageId;
            }
            if ((i2 & 16) != 0) {
                str5 = polaroidPhotoSelected.eventType;
            }
            String str6 = str5;
            String str7 = str3;
            return polaroidPhotoSelected.copy(str, str2, str7, str4, str6);
        }

        public static /* synthetic */ void getAddressId$annotations() {
        }

        public static /* synthetic */ void getEventType$annotations() {
        }

        public static /* synthetic */ void getImageId$annotations() {
        }

        public static /* synthetic */ void getPhotoAttributeType$annotations() {
        }

        public static /* synthetic */ void getSourceType$annotations() {
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$polaroid_shared_public_release(PolaroidPhotoSelected self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.addressId);
            output.encodeStringElement(serialDesc, 1, self.sourceType);
            output.encodeStringElement(serialDesc, 2, self.photoAttributeType);
            output.encodeStringElement(serialDesc, 3, self.imageId);
            if (!output.shouldEncodeElementDefault(serialDesc, 4) && Intrinsics.areEqual(self.eventType, "polaroid_photo_selected")) {
                return;
            }
            output.encodeStringElement(serialDesc, 4, self.eventType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSourceType() {
            return this.sourceType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPhotoAttributeType() {
            return this.photoAttributeType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getImageId() {
            return this.imageId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getEventType() {
            return this.eventType;
        }

        public final PolaroidPhotoSelected copy(String addressId, String sourceType, String photoAttributeType, String imageId, String eventType) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            return new PolaroidPhotoSelected(addressId, sourceType, photoAttributeType, imageId, eventType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PolaroidPhotoSelected)) {
                return false;
            }
            PolaroidPhotoSelected polaroidPhotoSelected = (PolaroidPhotoSelected) other;
            return Intrinsics.areEqual(this.addressId, polaroidPhotoSelected.addressId) && Intrinsics.areEqual(this.sourceType, polaroidPhotoSelected.sourceType) && Intrinsics.areEqual(this.photoAttributeType, polaroidPhotoSelected.photoAttributeType) && Intrinsics.areEqual(this.imageId, polaroidPhotoSelected.imageId) && Intrinsics.areEqual(this.eventType, polaroidPhotoSelected.eventType);
        }

        public final String getAddressId() {
            return this.addressId;
        }

        public final String getEventType() {
            return this.eventType;
        }

        public final String getImageId() {
            return this.imageId;
        }

        public final String getPhotoAttributeType() {
            return this.photoAttributeType;
        }

        public final String getSourceType() {
            return this.sourceType;
        }

        public int hashCode() {
            return this.eventType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.addressId.hashCode() * 31, 31, this.sourceType), 31, this.photoAttributeType), 31, this.imageId);
        }

        public String toString() {
            String str = this.addressId;
            String str2 = this.sourceType;
            String str3 = this.photoAttributeType;
            String str4 = this.imageId;
            String str5 = this.eventType;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PolaroidPhotoSelected(addressId=", str, ", sourceType=", str2, ", photoAttributeType=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", imageId=", str4, ", eventType=");
            return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PolaroidEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidEvent$SourceType;", "", "<init>", "(Ljava/lang/String;I)V", "THUMBNAIL", "CAROUSEL", "GALLERY", "TABS", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SourceType {
        THUMBNAIL,
        CAROUSEL,
        GALLERY,
        TABS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SourceType> getEntries() {
            return $ENTRIES;
        }
    }
}
