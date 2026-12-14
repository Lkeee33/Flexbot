package com.amazon.geospatial.offline.visualtile;

import a.D$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StylesheetResourceManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u0018\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0004HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/Metadata;", "", "tileTemplateURLs", "", "", "sprites", "glyphsTemplateURL", "glyphsRange", "", "fontsUsedInStylesheet", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTileTemplateURLs", "()Ljava/util/List;", "getSprites", "getGlyphsTemplateURL", "()Ljava/lang/String;", "getGlyphsRange", "getFontsUsedInStylesheet", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Metadata {
    private final List<String> fontsUsedInStylesheet;
    private final List<Integer> glyphsRange;
    private final String glyphsTemplateURL;
    private final List<String> sprites;

    @SerializedName("tiles-source")
    private final List<String> tileTemplateURLs;

    public Metadata(List<String> list, List<String> list2, String str, List<Integer> list3, List<String> list4) {
        this.tileTemplateURLs = list;
        this.sprites = list2;
        this.glyphsTemplateURL = str;
        this.glyphsRange = list3;
        this.fontsUsedInStylesheet = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Metadata copy$default(Metadata metadata, List list, List list2, String str, List list3, List list4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = metadata.tileTemplateURLs;
        }
        if ((i2 & 2) != 0) {
            list2 = metadata.sprites;
        }
        if ((i2 & 4) != 0) {
            str = metadata.glyphsTemplateURL;
        }
        if ((i2 & 8) != 0) {
            list3 = metadata.glyphsRange;
        }
        if ((i2 & 16) != 0) {
            list4 = metadata.fontsUsedInStylesheet;
        }
        List list5 = list4;
        String str2 = str;
        return metadata.copy(list, list2, str2, list3, list5);
    }

    public final List<String> component1() {
        return this.tileTemplateURLs;
    }

    public final List<String> component2() {
        return this.sprites;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGlyphsTemplateURL() {
        return this.glyphsTemplateURL;
    }

    public final List<Integer> component4() {
        return this.glyphsRange;
    }

    public final List<String> component5() {
        return this.fontsUsedInStylesheet;
    }

    public final Metadata copy(List<String> tileTemplateURLs, List<String> sprites, String glyphsTemplateURL, List<Integer> glyphsRange, List<String> fontsUsedInStylesheet) {
        return new Metadata(tileTemplateURLs, sprites, glyphsTemplateURL, glyphsRange, fontsUsedInStylesheet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Metadata)) {
            return false;
        }
        Metadata metadata = (Metadata) other;
        return Intrinsics.areEqual(this.tileTemplateURLs, metadata.tileTemplateURLs) && Intrinsics.areEqual(this.sprites, metadata.sprites) && Intrinsics.areEqual(this.glyphsTemplateURL, metadata.glyphsTemplateURL) && Intrinsics.areEqual(this.glyphsRange, metadata.glyphsRange) && Intrinsics.areEqual(this.fontsUsedInStylesheet, metadata.fontsUsedInStylesheet);
    }

    public final List<String> getFontsUsedInStylesheet() {
        return this.fontsUsedInStylesheet;
    }

    public final List<Integer> getGlyphsRange() {
        return this.glyphsRange;
    }

    public final String getGlyphsTemplateURL() {
        return this.glyphsTemplateURL;
    }

    public final List<String> getSprites() {
        return this.sprites;
    }

    public final List<String> getTileTemplateURLs() {
        return this.tileTemplateURLs;
    }

    public int hashCode() {
        List<String> list = this.tileTemplateURLs;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.sprites;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.glyphsTemplateURL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<Integer> list3 = this.glyphsRange;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.fontsUsedInStylesheet;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        List<String> list = this.tileTemplateURLs;
        List<String> list2 = this.sprites;
        String str = this.glyphsTemplateURL;
        List<Integer> list3 = this.glyphsRange;
        List<String> list4 = this.fontsUsedInStylesheet;
        StringBuilder sbM = CompositionImpl$$ExternalSyntheticOutline0.m("Metadata(tileTemplateURLs=", ", sprites=", ", glyphsTemplateURL=", list, list2);
        D$$ExternalSyntheticOutline1.m(str, ", glyphsRange=", ", fontsUsedInStylesheet=", sbM, list3);
        return D$$ExternalSyntheticOutline0.m(sbM, list4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
