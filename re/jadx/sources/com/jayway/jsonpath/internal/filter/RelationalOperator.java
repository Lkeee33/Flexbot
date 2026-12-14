package com.jayway.jsonpath.internal.filter;

import com.amazon.flex.scheduling.offers.offerdetails.OfferGroupMetricKeys;
import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import com.jayway.jsonpath.InvalidPathException;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Locale;

/* JADX INFO: loaded from: classes16.dex */
public enum RelationalOperator {
    GTE(">="),
    LTE("<="),
    EQ("=="),
    TSEQ("==="),
    NE("!="),
    TSNE("!=="),
    LT("<"),
    GT(">"),
    REGEX("=~"),
    NIN("NIN"),
    IN(IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE),
    CONTAINS("CONTAINS"),
    ALL("ALL"),
    SIZE("SIZE"),
    EXISTS("EXISTS"),
    TYPE("TYPE"),
    MATCHES("MATCHES"),
    EMPTY(OfferGroupMetricKeys.EMPTY),
    SUBSETOF("SUBSETOF"),
    ANYOF("ANYOF"),
    NONEOF("NONEOF");

    private final String operatorString;

    RelationalOperator(String str) {
        this.operatorString = str;
    }

    public static RelationalOperator fromString(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        for (RelationalOperator relationalOperator : values()) {
            if (relationalOperator.operatorString.equals(upperCase)) {
                return relationalOperator;
            }
        }
        throw new InvalidPathException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Filter operator ", str, " is not supported!"));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.operatorString;
    }
}
