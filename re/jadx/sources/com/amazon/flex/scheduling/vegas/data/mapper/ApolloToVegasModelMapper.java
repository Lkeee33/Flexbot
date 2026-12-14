package com.amazon.flex.scheduling.vegas.data.mapper;

import com.amazon.flex.scheduling.vegas.models.VegasFailure;
import com.amazon.weblab.metrics.MetricConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: ApolloToVegasModelMapper.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH&J\u0015\u0010\t\u001a\u00028\u00012\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/mapper/ApolloToVegasModelMapper;", "Data", MetricConstants.MetricKey.DOMAIN, "", "mapApolloFailureToVegasFailure", "Lcom/amazon/flex/scheduling/vegas/models/VegasFailure;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "mapQueryResultToVegasModels", "queryResult", "(Ljava/lang/Object;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ApolloToVegasModelMapper<Data, Domain> {
    VegasFailure mapApolloFailureToVegasFailure(Exception exception);

    Domain mapQueryResultToVegasModels(Data queryResult);
}
