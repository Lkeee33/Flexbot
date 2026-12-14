package com.amazon.majixplatform.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OfflineRegionConstants.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/amazon/majixplatform/util/OfflineRegionConstants;", "", "constantName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getConstantName", "()Ljava/lang/String;", "COSTFUNCTIONSUFFIX", "NAVPACKFILENAME", "COSTFUNCTIONDIR", "MAPPACKDIR", "NAVPACKDIR", "TILEPACKDIR", "STYLESHEETDIR", "OFFLINEDIR", "TEMPOFFLINEDIR", "TILEREGIONDIR", "CELLDIR", "STATIONSDIR", "TILESDIR", "TILERESOURCESDIR", "VISUALTILESTOPDIR", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OfflineRegionConstants {
    COSTFUNCTIONSUFFIX(com.amazon.geo.client.navigation.OfflineRegionConstants.COSTFUNCTIONSUFFIX),
    NAVPACKFILENAME("navpack"),
    COSTFUNCTIONDIR(com.amazon.geo.client.navigation.OfflineRegionConstants.COSTFUNCTIONDIR),
    MAPPACKDIR(com.amazon.geo.client.navigation.OfflineRegionConstants.MAPPACKDIR),
    NAVPACKDIR("navpack"),
    TILEPACKDIR(com.amazon.geo.client.navigation.OfflineRegionConstants.TILEPACKDIR),
    STYLESHEETDIR(com.amazon.geo.client.navigation.OfflineRegionConstants.STYLESHEETDIR),
    OFFLINEDIR(com.amazon.geo.client.navigation.OfflineRegionConstants.OFFLINEDIR),
    TEMPOFFLINEDIR("tempOffline"),
    TILEREGIONDIR("regions"),
    CELLDIR("cells"),
    STATIONSDIR("stations"),
    TILESDIR("tiles"),
    TILERESOURCESDIR("resources"),
    VISUALTILESTOPDIR("visualtiles");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String constantName;

    OfflineRegionConstants(String str) {
        this.constantName = str;
    }

    public static EnumEntries<OfflineRegionConstants> getEntries() {
        return $ENTRIES;
    }

    public final String getConstantName() {
        return this.constantName;
    }
}
