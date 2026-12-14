package org.maplibre.android.util;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.maplibre.android.WellKnownTileServer;
import org.maplibre.android.exceptions.MapLibreConfigurationException;

/* JADX INFO: loaded from: classes21.dex */
public class TileServerOptions implements Parcelable {
    public static final Parcelable.Creator<TileServerOptions> CREATOR = new Parcelable.Creator<TileServerOptions>() { // from class: org.maplibre.android.util.TileServerOptions.1
        @Override // android.os.Parcelable.Creator
        public final TileServerOptions createFromParcel(@NonNull Parcel parcel) {
            return new TileServerOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final TileServerOptions[] newArray(int i2) {
            return new TileServerOptions[i2];
        }
    };

    @Keep
    private String apiKeyParameterName;

    @Keep
    private boolean apiKeyRequired;

    @Keep
    private String baseURL;

    @Keep
    private String defaultStyle;

    @Keep
    private DefaultStyle[] defaultStyles;

    @Keep
    private String glyphsDomainName;

    @Keep
    private String glyphsTemplate;

    @Nullable
    @Keep
    private String glyphsVersionPrefix;

    @Keep
    private String sourceDomainName;

    @Keep
    private String sourceTemplate;

    @Nullable
    @Keep
    private String sourceVersionPrefix;

    @Keep
    private String spritesDomainName;

    @Keep
    private String spritesTemplate;

    @Nullable
    @Keep
    private String spritesVersionPrefix;

    @Keep
    private String styleDomainName;

    @Keep
    private String styleTemplate;

    @Nullable
    @Keep
    private String styleVersionPrefix;

    @Keep
    private String tileDomainName;

    @Keep
    private String tileTemplate;

    @Nullable
    @Keep
    private String tileVersionPrefix;

    @Keep
    private String uriSchemeAlias;

    /* JADX INFO: renamed from: org.maplibre.android.util.TileServerOptions$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$org$maplibre$android$WellKnownTileServer;

        static {
            int[] iArr = new int[WellKnownTileServer.values().length];
            $SwitchMap$org$maplibre$android$WellKnownTileServer = iArr;
            try {
                iArr[WellKnownTileServer.Mapbox.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$maplibre$android$WellKnownTileServer[WellKnownTileServer.MapTiler.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$maplibre$android$WellKnownTileServer[WellKnownTileServer.MapLibre.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public TileServerOptions(Parcel parcel) {
        this.baseURL = parcel.readString();
        this.uriSchemeAlias = parcel.readString();
        this.sourceTemplate = parcel.readString();
        this.sourceDomainName = parcel.readString();
        this.sourceVersionPrefix = parcel.readString();
        this.styleTemplate = parcel.readString();
        this.styleDomainName = parcel.readString();
        this.styleVersionPrefix = parcel.readString();
        this.spritesTemplate = parcel.readString();
        this.spritesDomainName = parcel.readString();
        this.spritesVersionPrefix = parcel.readString();
        this.glyphsTemplate = parcel.readString();
        this.glyphsDomainName = parcel.readString();
        this.glyphsVersionPrefix = parcel.readString();
        this.tileTemplate = parcel.readString();
        this.tileDomainName = parcel.readString();
        this.tileVersionPrefix = parcel.readString();
        this.apiKeyParameterName = parcel.readString();
        this.apiKeyRequired = parcel.readByte() != 0;
        this.defaultStyle = parcel.readString();
        parcel.createTypedArray(DefaultStyle.CREATOR);
    }

    @Keep
    public TileServerOptions(String str, String str2, String str3, String str4, @Nullable String str5, String str6, String str7, @Nullable String str8, String str9, String str10, @Nullable String str11, String str12, String str13, @Nullable String str14, String str15, String str16, @Nullable String str17, String str18, boolean z2, String str19, DefaultStyle[] defaultStyleArr) {
        this.baseURL = str;
        this.uriSchemeAlias = str2;
        this.sourceTemplate = str3;
        this.sourceDomainName = str4;
        this.sourceVersionPrefix = str5;
        this.styleTemplate = str6;
        this.styleDomainName = str7;
        this.styleVersionPrefix = str8;
        this.spritesTemplate = str9;
        this.spritesDomainName = str10;
        this.spritesVersionPrefix = str11;
        this.glyphsTemplate = str12;
        this.glyphsDomainName = str13;
        this.glyphsVersionPrefix = str14;
        this.tileTemplate = str15;
        this.tileDomainName = str16;
        this.tileVersionPrefix = str17;
        this.apiKeyParameterName = str18;
        this.defaultStyles = defaultStyleArr;
        this.defaultStyle = str19;
        this.apiKeyRequired = z2;
    }

    @NonNull
    @Keep
    private static native TileServerOptions defaultConfiguration();

    public static TileServerOptions get(WellKnownTileServer wellKnownTileServer) {
        int i2 = AnonymousClass2.$SwitchMap$org$maplibre$android$WellKnownTileServer[wellKnownTileServer.ordinal()];
        if (i2 == 1) {
            return mapboxConfiguration();
        }
        if (i2 == 2) {
            return mapTilerConfiguration();
        }
        if (i2 == 3) {
            return mapLibreConfiguration();
        }
        throw new MapLibreConfigurationException("Unknown tile server");
    }

    @NonNull
    @Keep
    private static native TileServerOptions mapLibreConfiguration();

    @NonNull
    @Keep
    private static native TileServerOptions mapTilerConfiguration();

    @NonNull
    @Keep
    private static native TileServerOptions mapboxConfiguration();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final DefaultStyle[] getDefaultStyles() {
        return this.defaultStyles;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i2) {
        parcel.writeString(this.baseURL);
        parcel.writeString(this.uriSchemeAlias);
        parcel.writeString(this.sourceTemplate);
        parcel.writeString(this.sourceDomainName);
        parcel.writeString(this.sourceVersionPrefix);
        parcel.writeString(this.styleTemplate);
        parcel.writeString(this.styleDomainName);
        parcel.writeString(this.styleVersionPrefix);
        parcel.writeString(this.spritesTemplate);
        parcel.writeString(this.spritesDomainName);
        parcel.writeString(this.spritesVersionPrefix);
        parcel.writeString(this.glyphsTemplate);
        parcel.writeString(this.glyphsDomainName);
        parcel.writeString(this.glyphsVersionPrefix);
        parcel.writeString(this.tileTemplate);
        parcel.writeString(this.tileDomainName);
        parcel.writeString(this.tileVersionPrefix);
        parcel.writeString(this.apiKeyParameterName);
        parcel.writeByte(this.apiKeyRequired ? (byte) 1 : (byte) 0);
        parcel.writeString(this.defaultStyle);
        parcel.writeTypedArray(this.defaultStyles, 0);
    }
}
