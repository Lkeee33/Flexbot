package com.amazon.lastmile.mobile.http.config;

import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationParser;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpConfiguration.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0005j\u0002`\u00062\u001a\b\u0004\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b*\"\u0010\t\"\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00052\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"Lkotlin/Function2;", "Lcom/amazon/lastmile/mobile/http/config/TypedMap;", "Lcom/amazon/lastmile/mobile/http/config/MutableTypedMap;", "", "configure", "Lkotlin/Function1;", "Lcom/amazon/lastmile/mobile/http/config/HttpConfiguration;", "httpConfiguration", "(Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function1;", MetricsConfigurationParser.HTTP_CONFIGURATION_FIELD, "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class HttpConfigurationKt {
    public static final Function1<TypedMap, TypedMap> httpConfiguration(final Function2<? super TypedMap, ? super MutableTypedMap, Unit> configure) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        return new Function1<TypedMap, MutableTypedMap>() { // from class: com.amazon.lastmile.mobile.http.config.HttpConfigurationKt.httpConfiguration.1
            @Override // kotlin.jvm.functions.Function1
            public final MutableTypedMap invoke(TypedMap typedMap) {
                Intrinsics.checkNotNullParameter(typedMap, "<this>");
                MutableTypedMap MutableTypedMap = MutableTypedMapKt.MutableTypedMap(new Pair[0]);
                configure.invoke(typedMap, MutableTypedMap);
                return MutableTypedMap;
            }
        };
    }
}
