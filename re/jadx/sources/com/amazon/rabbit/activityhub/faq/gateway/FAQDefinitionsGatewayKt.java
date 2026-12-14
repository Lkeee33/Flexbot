package com.amazon.rabbit.activityhub.faq.gateway;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: FAQDefinitionsGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u001d\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"FAQStringToTypeMap", "", "", "Lcom/amazon/rabbit/activityhub/faq/gateway/FAQType;", "getFAQStringToTypeMap", "()Ljava/util/Map;", "FAQStringToMetadataMap", "Lcom/amazon/rabbit/activityhub/faq/gateway/FAQMetadataType;", "getFAQStringToMetadataMap", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FAQDefinitionsGatewayKt {
    private static final Map<String, FAQType> FAQStringToTypeMap = MapsKt__MapsKt.mapOf(TuplesKt.to("FAQ_GENERIC_WIDGET", FAQType.GENERIC_WIDGET), TuplesKt.to("FAQ_REWARDS_POINT_WIDGET", FAQType.REWARDS_POINT_TABLE), TuplesKt.to("STANDINGS_DEFINITION_WIDGET", FAQType.STANDING_DEFINITION));
    private static final Map<String, FAQMetadataType> FAQStringToMetadataMap = MapsKt__MapsKt.mapOf(TuplesKt.to("RELIABILITY", FAQMetadataType.STANDINGS_RELIABILITY), TuplesKt.to("OVERALL_DELIVERY_QUALITY", FAQMetadataType.STANDINGS_DELIVERY), TuplesKt.to("FLEX_FLAIR", FAQMetadataType.ACHIEVEMENTS_FLEX_FLAIR));

    public static final Map<String, FAQMetadataType> getFAQStringToMetadataMap() {
        return FAQStringToMetadataMap;
    }

    public static final Map<String, FAQType> getFAQStringToTypeMap() {
        return FAQStringToTypeMap;
    }
}
