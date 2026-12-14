package com.amazon.geospatial.offline.visualtile;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StylesheetResourceManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/StyleSheetFetchResult;", "", "tileTemplateUrls", "", "", "resources", "Lcom/amazon/geospatial/offline/visualtile/StyleSheetResource;", "styleSheetMetadata", "Lcom/amazon/geospatial/offline/visualtile/StyleSheetMetadata;", "<init>", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "getTileTemplateUrls", "()Ljava/util/Set;", "getResources", "getStyleSheetMetadata", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StyleSheetFetchResult {
    private final Set<StyleSheetResource> resources;
    private final Set<StyleSheetMetadata> styleSheetMetadata;
    private final Set<String> tileTemplateUrls;

    public StyleSheetFetchResult() {
        this(null, null, null, 7, null);
    }

    public StyleSheetFetchResult(Set<String> tileTemplateUrls, Set<StyleSheetResource> resources, Set<StyleSheetMetadata> styleSheetMetadata) {
        Intrinsics.checkNotNullParameter(tileTemplateUrls, "tileTemplateUrls");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(styleSheetMetadata, "styleSheetMetadata");
        this.tileTemplateUrls = tileTemplateUrls;
        this.resources = resources;
        this.styleSheetMetadata = styleSheetMetadata;
    }

    public /* synthetic */ StyleSheetFetchResult(Set set, Set set2, Set set3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new LinkedHashSet() : set, (i2 & 2) != 0 ? new LinkedHashSet() : set2, (i2 & 4) != 0 ? new LinkedHashSet() : set3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StyleSheetFetchResult copy$default(StyleSheetFetchResult styleSheetFetchResult, Set set, Set set2, Set set3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = styleSheetFetchResult.tileTemplateUrls;
        }
        if ((i2 & 2) != 0) {
            set2 = styleSheetFetchResult.resources;
        }
        if ((i2 & 4) != 0) {
            set3 = styleSheetFetchResult.styleSheetMetadata;
        }
        return styleSheetFetchResult.copy(set, set2, set3);
    }

    public final Set<String> component1() {
        return this.tileTemplateUrls;
    }

    public final Set<StyleSheetResource> component2() {
        return this.resources;
    }

    public final Set<StyleSheetMetadata> component3() {
        return this.styleSheetMetadata;
    }

    public final StyleSheetFetchResult copy(Set<String> tileTemplateUrls, Set<StyleSheetResource> resources, Set<StyleSheetMetadata> styleSheetMetadata) {
        Intrinsics.checkNotNullParameter(tileTemplateUrls, "tileTemplateUrls");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(styleSheetMetadata, "styleSheetMetadata");
        return new StyleSheetFetchResult(tileTemplateUrls, resources, styleSheetMetadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleSheetFetchResult)) {
            return false;
        }
        StyleSheetFetchResult styleSheetFetchResult = (StyleSheetFetchResult) other;
        return Intrinsics.areEqual(this.tileTemplateUrls, styleSheetFetchResult.tileTemplateUrls) && Intrinsics.areEqual(this.resources, styleSheetFetchResult.resources) && Intrinsics.areEqual(this.styleSheetMetadata, styleSheetFetchResult.styleSheetMetadata);
    }

    public final Set<StyleSheetResource> getResources() {
        return this.resources;
    }

    public final Set<StyleSheetMetadata> getStyleSheetMetadata() {
        return this.styleSheetMetadata;
    }

    public final Set<String> getTileTemplateUrls() {
        return this.tileTemplateUrls;
    }

    public int hashCode() {
        return this.styleSheetMetadata.hashCode() + FtsTableInfo$$ExternalSyntheticOutline0.m(this.resources, this.tileTemplateUrls.hashCode() * 31, 31);
    }

    public String toString() {
        Set<String> set = this.tileTemplateUrls;
        Set<StyleSheetResource> set2 = this.resources;
        Set<StyleSheetMetadata> set3 = this.styleSheetMetadata;
        StringBuilder sb = new StringBuilder("StyleSheetFetchResult(tileTemplateUrls=");
        sb.append(set);
        sb.append(", resources=");
        sb.append(set2);
        sb.append(", styleSheetMetadata=");
        return FtsTableInfo$$ExternalSyntheticOutline1.m(sb, set3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
