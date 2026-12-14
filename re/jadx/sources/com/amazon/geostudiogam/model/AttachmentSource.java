package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.logging.util.LogConstants;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttachmentSource.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \f2\u00020\u0001:\u0005\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/geostudiogam/model/AttachmentSource;", "", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "Alexandria", "MediaCatalogService", LogConstants.S3, "SdkUnknown", "Companion", "Lcom/amazon/geostudiogam/model/AttachmentSource$Alexandria;", "Lcom/amazon/geostudiogam/model/AttachmentSource$MediaCatalogService;", "Lcom/amazon/geostudiogam/model/AttachmentSource$S3;", "Lcom/amazon/geostudiogam/model/AttachmentSource$SdkUnknown;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AttachmentSource {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<AttachmentSource> values = CollectionsKt__CollectionsKt.listOf((Object[]) new AttachmentSource[]{Alexandria.INSTANCE, MediaCatalogService.INSTANCE, S3.INSTANCE});

    /* JADX INFO: compiled from: AttachmentSource.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/AttachmentSource$Alexandria;", "Lcom/amazon/geostudiogam/model/AttachmentSource;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Alexandria extends AttachmentSource {
        public static final Alexandria INSTANCE = new Alexandria();
        private static final String value = "Alexandria";

        private Alexandria() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.AttachmentSource
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Alexandria";
        }
    }

    /* JADX INFO: compiled from: AttachmentSource.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/geostudiogam/model/AttachmentSource$Companion;", "", "<init>", "()V", "fromValue", "Lcom/amazon/geostudiogam/model/AttachmentSource;", "value", "", "values", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AttachmentSource fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            int iHashCode = value.hashCode();
            if (iHashCode != -558578368) {
                if (iHashCode != 2624) {
                    if (iHashCode == 118121361 && value.equals("Alexandria")) {
                        return Alexandria.INSTANCE;
                    }
                } else if (value.equals(LogConstants.S3)) {
                    return S3.INSTANCE;
                }
            } else if (value.equals("MediaCatalogService")) {
                return MediaCatalogService.INSTANCE;
            }
            return new SdkUnknown(value);
        }

        public final List<AttachmentSource> values() {
            return AttachmentSource.values;
        }
    }

    /* JADX INFO: compiled from: AttachmentSource.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/AttachmentSource$MediaCatalogService;", "Lcom/amazon/geostudiogam/model/AttachmentSource;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MediaCatalogService extends AttachmentSource {
        public static final MediaCatalogService INSTANCE = new MediaCatalogService();
        private static final String value = "MediaCatalogService";

        private MediaCatalogService() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.AttachmentSource
        public String getValue() {
            return value;
        }

        public String toString() {
            return "MediaCatalogService";
        }
    }

    /* JADX INFO: compiled from: AttachmentSource.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/AttachmentSource$S3;", "Lcom/amazon/geostudiogam/model/AttachmentSource;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class S3 extends AttachmentSource {
        public static final S3 INSTANCE = new S3();
        private static final String value = LogConstants.S3;

        private S3() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.AttachmentSource
        public String getValue() {
            return value;
        }

        public String toString() {
            return LogConstants.S3;
        }
    }

    /* JADX INFO: compiled from: AttachmentSource.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/geostudiogam/model/AttachmentSource$SdkUnknown;", "Lcom/amazon/geostudiogam/model/AttachmentSource;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "component1", "copy", "equals", "", "other", "", "hashCode", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SdkUnknown extends AttachmentSource {
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkUnknown(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ SdkUnknown copy$default(SdkUnknown sdkUnknown, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = sdkUnknown.value;
            }
            return sdkUnknown.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final SdkUnknown copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new SdkUnknown(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SdkUnknown) && Intrinsics.areEqual(this.value, ((SdkUnknown) other).value);
        }

        @Override // com.amazon.geostudiogam.model.AttachmentSource
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SdkUnknown(", getValue(), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private AttachmentSource() {
    }

    public /* synthetic */ AttachmentSource(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getValue();
}
