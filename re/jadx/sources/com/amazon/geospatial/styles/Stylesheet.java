package com.amazon.geospatial.styles;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: Stylesheet.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002>?Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020,J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0083\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u00109\u001a\u00020,2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010;\u001a\u00020<HÖ\u0081\u0004J\n\u0010=\u001a\u00020\u0003HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014¨\u0006@"}, d2 = {"Lcom/amazon/geospatial/styles/Stylesheet;", "", Constants.URL_ENCODING, "", "id", "name", "provider", "version", "status", "maxZoom", "country", "locale", "Ljava/util/Locale;", com.facebook.hermes.intl.Constants.SENSITIVITY_VARIANT, "cdn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getId", "setId", "getName", "setName", "getProvider", "setProvider", "getVersion", "setVersion", "getStatus", "setStatus", "getMaxZoom", "setMaxZoom", "getCountry", "setCountry", "getLocale", "()Ljava/util/Locale;", "getVariant", "setVariant", "getCdn", "setCdn", "getWebserviceEndpoint", "Lcom/amazon/geospatial/styles/WebServiceEndpoint;", "isDark", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "Variant", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Stylesheet {
    public static final String AMZN = "Amazon";
    public static final String GAIA = "Gaia";
    public static final String HERE = "Here";
    public static final String MAPBOX = "Mapbox";

    @SerializedName("cdn")
    private String cdn;

    @SerializedName("country")
    private String country;

    @SerializedName("id")
    private String id;

    @SerializedName("locale")
    private final Locale locale;

    @SerializedName("maxZoom")
    private String maxZoom;

    @SerializedName("name")
    private String name;

    @SerializedName("provider")
    private String provider;

    @SerializedName("status")
    private String status;

    @SerializedName(Constants.URL_ENCODING)
    private String url;

    @SerializedName(com.facebook.hermes.intl.Constants.SENSITIVITY_VARIANT)
    private String variant;

    @SerializedName("version")
    private String version;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> darkVariants = SetsKt__SetsKt.setOf((Object[]) new String[]{Variant.DARK.toString(), Variant.DARK_LARGE.toString()});

    /* JADX INFO: compiled from: Stylesheet.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/geospatial/styles/Stylesheet$Companion;", "", "<init>", "()V", "darkVariants", "", "", "getDarkVariants", "()Ljava/util/Set;", "GAIA", "AMZN", "HERE", "MAPBOX", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<String> getDarkVariants() {
            return Stylesheet.darkVariants;
        }
    }

    /* JADX INFO: compiled from: Stylesheet.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/geospatial/styles/Stylesheet$Variant;", "", com.facebook.hermes.intl.Constants.SENSITIVITY_VARIANT, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getVariant", "()Ljava/lang/String;", "PRIMARY", "DARK", "PRIMARY_LARGE", "DARK_LARGE", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Variant {
        PRIMARY("PRIMARY"),
        DARK("DARK"),
        PRIMARY_LARGE("PRIMARY_LARGE"),
        DARK_LARGE("DARK_LARGE");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String variant;

        Variant(String str) {
            this.variant = str;
        }

        public static EnumEntries<Variant> getEntries() {
            return $ENTRIES;
        }

        public final String getVariant() {
            return this.variant;
        }
    }

    public Stylesheet(String url, String id, String name, String provider, String version, String str, String str2, String str3, Locale locale, String str4, String str5) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(version, "version");
        this.url = url;
        this.id = id;
        this.name = name;
        this.provider = provider;
        this.version = version;
        this.status = str;
        this.maxZoom = str2;
        this.country = str3;
        this.locale = locale;
        this.variant = str4;
        this.cdn = str5;
    }

    public static /* synthetic */ Stylesheet copy$default(Stylesheet stylesheet, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Locale locale, String str9, String str10, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stylesheet.url;
        }
        if ((i2 & 2) != 0) {
            str2 = stylesheet.id;
        }
        if ((i2 & 4) != 0) {
            str3 = stylesheet.name;
        }
        if ((i2 & 8) != 0) {
            str4 = stylesheet.provider;
        }
        if ((i2 & 16) != 0) {
            str5 = stylesheet.version;
        }
        if ((i2 & 32) != 0) {
            str6 = stylesheet.status;
        }
        if ((i2 & 64) != 0) {
            str7 = stylesheet.maxZoom;
        }
        if ((i2 & 128) != 0) {
            str8 = stylesheet.country;
        }
        if ((i2 & 256) != 0) {
            locale = stylesheet.locale;
        }
        if ((i2 & 512) != 0) {
            str9 = stylesheet.variant;
        }
        if ((i2 & 1024) != 0) {
            str10 = stylesheet.cdn;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str8;
        Locale locale2 = locale;
        String str14 = str6;
        String str15 = str7;
        String str16 = str5;
        String str17 = str3;
        return stylesheet.copy(str, str2, str17, str4, str16, str14, str15, str13, locale2, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCdn() {
        return this.cdn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMaxZoom() {
        return this.maxZoom;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Locale getLocale() {
        return this.locale;
    }

    public final Stylesheet copy(String url, String id, String name, String provider, String version, String status, String maxZoom, String country, Locale locale, String variant, String cdn) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(version, "version");
        return new Stylesheet(url, id, name, provider, version, status, maxZoom, country, locale, variant, cdn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Stylesheet)) {
            return false;
        }
        Stylesheet stylesheet = (Stylesheet) other;
        return Intrinsics.areEqual(this.url, stylesheet.url) && Intrinsics.areEqual(this.id, stylesheet.id) && Intrinsics.areEqual(this.name, stylesheet.name) && Intrinsics.areEqual(this.provider, stylesheet.provider) && Intrinsics.areEqual(this.version, stylesheet.version) && Intrinsics.areEqual(this.status, stylesheet.status) && Intrinsics.areEqual(this.maxZoom, stylesheet.maxZoom) && Intrinsics.areEqual(this.country, stylesheet.country) && Intrinsics.areEqual(this.locale, stylesheet.locale) && Intrinsics.areEqual(this.variant, stylesheet.variant) && Intrinsics.areEqual(this.cdn, stylesheet.cdn);
    }

    public final String getCdn() {
        return this.cdn;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getId() {
        return this.id;
    }

    public final Locale getLocale() {
        return this.locale;
    }

    public final String getMaxZoom() {
        return this.maxZoom;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVariant() {
        return this.variant;
    }

    public final String getVersion() {
        return this.version;
    }

    public final WebServiceEndpoint getWebserviceEndpoint() {
        if (!StringsKt__StringsJVMKt.equals(this.provider, GAIA, true) && !StringsKt__StringsJVMKt.equals(this.provider, AMZN, true)) {
            if (StringsKt__StringsJVMKt.equals(this.provider, MAPBOX, true)) {
                return WebServiceEndpoint.MAPBOX;
            }
            if (StringsKt__StringsJVMKt.equals(this.provider, HERE, true)) {
                return WebServiceEndpoint.HERE;
            }
            MLog.e$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Failed to parse provider ", this.provider), null, null, 12, null);
            return WebServiceEndpoint.AMAZON;
        }
        return WebServiceEndpoint.AMAZON;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.url.hashCode() * 31, 31, this.id), 31, this.name), 31, this.provider), 31, this.version);
        String str = this.status;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.maxZoom;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.country;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Locale locale = this.locale;
        int iHashCode4 = (iHashCode3 + (locale == null ? 0 : locale.hashCode())) * 31;
        String str4 = this.variant;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cdn;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isDark() {
        return CollectionsKt___CollectionsKt.contains(darkVariants, this.variant);
    }

    public final void setCdn(String str) {
        this.cdn = str;
    }

    public final void setCountry(String str) {
        this.country = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setMaxZoom(String str) {
        this.maxZoom = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setProvider(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.provider = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final void setVariant(String str) {
        this.variant = str;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public String toString() {
        String str = this.url;
        String str2 = this.id;
        String str3 = this.name;
        String str4 = this.provider;
        String str5 = this.version;
        String str6 = this.status;
        String str7 = this.maxZoom;
        String str8 = this.country;
        Locale locale = this.locale;
        String str9 = this.variant;
        String str10 = this.cdn;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Stylesheet(url=", str, ", id=", str2, ", name=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", provider=", str4, ", version=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", status=", str6, ", maxZoom=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", country=", str8, ", locale=");
        sbM.append(locale);
        sbM.append(", variant=");
        sbM.append(str9);
        sbM.append(", cdn=");
        return G$$ExternalSyntheticOutline0.m(sbM, str10, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
