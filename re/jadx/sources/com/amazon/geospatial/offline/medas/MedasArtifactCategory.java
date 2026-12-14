package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactCategory.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasArtifactCategory;", "", "<init>", "(Ljava/lang/String;I)V", "NAVIGATION_ARTIFACT", "VISUALIZATION_ARTIFACT", "UNKNOWN", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MedasArtifactCategory {
    NAVIGATION_ARTIFACT,
    VISUALIZATION_ARTIFACT,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MedasArtifactCategory.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasArtifactCategory$Companion;", "", "<init>", "()V", "fromValue", "Lcom/amazon/geospatial/offline/medas/MedasArtifactCategory;", "value", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MedasArtifactCategory fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (Intrinsics.areEqual(value, "NAVIGATION_ARTIFACT")) {
                return MedasArtifactCategory.NAVIGATION_ARTIFACT;
            }
            if (Intrinsics.areEqual(value, "VISUALIZATION_ARTIFACT")) {
                return MedasArtifactCategory.VISUALIZATION_ARTIFACT;
            }
            MLog.e$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("fromValue: unable to map ", value, " to enum"), null, null, 12, null);
            return MedasArtifactCategory.UNKNOWN;
        }
    }

    public static EnumEntries<MedasArtifactCategory> getEntries() {
        return $ENTRIES;
    }
}
