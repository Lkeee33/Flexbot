package com.amazon.lastmile.mobile.http.config;

import com.amazon.rabbit.android.accessinformation.citibox.CitiboxBleTimeline;
import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'AE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Country.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lcom/amazon/lastmile/mobile/http/config/Country;", "", "region", "Lcom/amazon/lastmile/mobile/http/config/Region;", "<init>", "(Ljava/lang/String;ILcom/amazon/lastmile/mobile/http/config/Region;)V", "getRegion", "()Lcom/amazon/lastmile/mobile/http/config/Region;", "AE", "AT", "AU", "BE", CitiboxBleTimeline.BLE_READY, "CA", "DE", "EG", "ES", "FR", "GB", "IE", IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, "IT", "JP", "MX", "NL", "SA", "SG", "TR", "US", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Country {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Country[] $VALUES;
    public static final Country AE;
    public static final Country AT;
    public static final Country AU;
    public static final Country BE;
    public static final Country BR;
    public static final Country CA;
    public static final Country DE;
    public static final Country EG;
    public static final Country ES;
    public static final Country FR;
    public static final Country GB;
    public static final Country IE;
    public static final Country IN;
    public static final Country IT;
    public static final Country JP;
    public static final Country MX;
    public static final Country NL;
    public static final Country SA;
    public static final Country SG;
    public static final Country TR;
    public static final Country US;
    private final Region region;

    private static final /* synthetic */ Country[] $values() {
        return new Country[]{AE, AT, AU, BE, BR, CA, DE, EG, ES, FR, GB, IE, IN, IT, JP, MX, NL, SA, SG, TR, US};
    }

    static {
        Region region = Region.EU;
        AE = new Country("AE", 0, region);
        AT = new Country("AT", 1, region);
        Region region2 = Region.FE;
        AU = new Country("AU", 2, region2);
        BE = new Country("BE", 3, region);
        Region region3 = Region.NA;
        BR = new Country(CitiboxBleTimeline.BLE_READY, 4, region3);
        CA = new Country("CA", 5, region3);
        DE = new Country("DE", 6, region);
        EG = new Country("EG", 7, region);
        ES = new Country("ES", 8, region);
        FR = new Country("FR", 9, region);
        GB = new Country("GB", 10, region);
        IE = new Country("IE", 11, region);
        IN = new Country(IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, 12, region);
        IT = new Country("IT", 13, region);
        JP = new Country("JP", 14, region2);
        MX = new Country("MX", 15, region3);
        NL = new Country("NL", 16, region);
        SA = new Country("SA", 17, region);
        SG = new Country("SG", 18, region2);
        TR = new Country("TR", 19, region);
        US = new Country("US", 20, region3);
        Country[] countryArr$values = $values();
        $VALUES = countryArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(countryArr$values);
    }

    private Country(String str, int i2, Region region) {
        super(str, i2);
        this.region = region;
    }

    public static EnumEntries<Country> getEntries() {
        return $ENTRIES;
    }

    public static Country valueOf(String str) {
        return (Country) Enum.valueOf(Country.class, str);
    }

    public static Country[] values() {
        return (Country[]) $VALUES.clone();
    }

    public final Region getRegion() {
        return this.region;
    }
}
