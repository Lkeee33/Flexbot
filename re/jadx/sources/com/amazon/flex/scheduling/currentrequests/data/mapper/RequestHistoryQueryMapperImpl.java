package com.amazon.flex.scheduling.currentrequests.data.mapper;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.apollo.flex.scheduling.graphql.models.RequestsHistoryQuery;
import com.amazon.flex.scheduling.vegas.data.mapper.BaseApolloToVegasModelMapper;
import com.amazon.flex.scheduling.vegas.data.operation.RequestsHistoryQueryOperation;
import com.amazon.flex.scheduling.vegas.models.CardDetails;
import com.amazon.flex.scheduling.vegas.models.VegasFailure;
import com.amazon.flex.scheduling.vegas.presentation.models.VegasRow;
import com.amazon.rabbit.android.log.RLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestHistoryQueryMapperImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J2\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014H\u0002¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/currentrequests/data/mapper/RequestHistoryQueryMapperImpl;", "Lcom/amazon/flex/scheduling/vegas/data/mapper/BaseApolloToVegasModelMapper;", "Lcom/amazon/flex/scheduling/currentrequests/data/mapper/RequestHistoryQueryMapper;", "<init>", "()V", "mapApolloFailureToVegasFailure", "Lcom/amazon/flex/scheduling/vegas/models/VegasFailure;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "mapQueryResultToVegasModels", "Lcom/amazon/flex/scheduling/vegas/data/operation/RequestsHistoryQueryOperation$RequestsHistoryResult;", "queryResult", "Lcom/amazon/apollo/flex/scheduling/graphql/models/RequestsHistoryQuery$RequestsHistory;", "mapSectionsToViewModels", "", "sections", "", "Lcom/amazon/apollo/flex/scheduling/graphql/models/RequestsHistoryQuery$Section;", "vegasRowList", "", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "cardDetailsList", "Lcom/amazon/flex/scheduling/vegas/models/CardDetails;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RequestHistoryQueryMapperImpl extends BaseApolloToVegasModelMapper implements RequestHistoryQueryMapper {
    public static final int $stable = 0;

    private final void mapSectionsToViewModels(List<RequestsHistoryQuery.Section> sections, List<VegasRow> vegasRowList, List<CardDetails> cardDetailsList) {
        for (RequestsHistoryQuery.Section section : sections) {
            if (!Intrinsics.areEqual(section.get__typename(), "ContainerListSection")) {
                RLog.e("RequestHistoryQueryMapperImpl", "Type of " + section.get__typename() + " is not supported", (Throwable) null);
                throw new NotImplementedError("An operation is not implemented: Metric here");
            }
            mapSectionToViewModels(vegasRowList, cardDetailsList, section.getContainerListSectionFragment());
        }
    }

    @Override // com.amazon.flex.scheduling.vegas.data.mapper.ApolloToVegasModelMapper
    public VegasFailure mapApolloFailureToVegasFailure(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return baseFailureMapping(exception);
    }

    @Override // com.amazon.flex.scheduling.vegas.data.mapper.ApolloToVegasModelMapper
    public RequestsHistoryQueryOperation.RequestsHistoryResult mapQueryResultToVegasModels(RequestsHistoryQuery.RequestsHistory queryResult) {
        Intrinsics.checkNotNullParameter(queryResult, "queryResult");
        ArrayList arrayList = new ArrayList();
        mapSectionsToViewModels(queryResult.getSections(), arrayList, new ArrayList());
        return new RequestsHistoryQueryOperation.RequestsHistoryResult(queryResult.getNavigationTitle(), arrayList);
    }
}
