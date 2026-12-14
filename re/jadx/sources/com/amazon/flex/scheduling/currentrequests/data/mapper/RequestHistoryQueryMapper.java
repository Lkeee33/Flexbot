package com.amazon.flex.scheduling.currentrequests.data.mapper;

import com.amazon.apollo.flex.scheduling.graphql.models.RequestsHistoryQuery;
import com.amazon.flex.scheduling.vegas.data.mapper.ApolloToVegasModelMapper;
import com.amazon.flex.scheduling.vegas.data.operation.RequestsHistoryQueryOperation;
import kotlin.Metadata;

/* JADX INFO: compiled from: RequestHistoryQueryMapper.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/currentrequests/data/mapper/RequestHistoryQueryMapper;", "Lcom/amazon/flex/scheduling/vegas/data/mapper/ApolloToVegasModelMapper;", "Lcom/amazon/apollo/flex/scheduling/graphql/models/RequestsHistoryQuery$RequestsHistory;", "Lcom/amazon/flex/scheduling/vegas/data/operation/RequestsHistoryQueryOperation$RequestsHistoryResult;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RequestHistoryQueryMapper extends ApolloToVegasModelMapper<RequestsHistoryQuery.RequestsHistory, RequestsHistoryQueryOperation.RequestsHistoryResult> {
}
