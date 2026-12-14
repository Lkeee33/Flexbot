package com.amazon.geostudio.sdk.api.geostudiogam.contract;

import com.amazon.geostudiogam.model.IdentifierType;
import com.amazon.geostudiogam.model.NodeType;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: GeoStudioGAMService.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/geostudio/sdk/api/geostudiogam/contract/GeoStudioGAMService;", "", "getCanonicalAttribute", "Lkotlin/Result;", "Lcom/amazon/geostudio/sdk/api/geostudiogam/contract/GeoStudioGAMRawResponse;", RabbitGeoStudioLaunchContext.PARAM_ENTITY_ID, "", "entityType", "Lcom/amazon/geostudiogam/model/NodeType;", "getCanonicalAttribute-0E7RQCE", "(Ljava/lang/String;Lcom/amazon/geostudiogam/model/NodeType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFeaturesForEntity", "id", "idType", "Lcom/amazon/geostudiogam/model/IdentifierType;", "getFeaturesForEntity-0E7RQCE", "(Ljava/lang/String;Lcom/amazon/geostudiogam/model/IdentifierType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeoStudioGAMService {
    /* JADX INFO: renamed from: getCanonicalAttribute-0E7RQCE, reason: not valid java name */
    Object mo12214getCanonicalAttribute0E7RQCE(String str, NodeType nodeType, Continuation<? super Result<GeoStudioGAMRawResponse>> continuation);

    /* JADX INFO: renamed from: getFeaturesForEntity-0E7RQCE, reason: not valid java name */
    Object mo12215getFeaturesForEntity0E7RQCE(String str, IdentifierType identifierType, Continuation<? super Result<GeoStudioGAMRawResponse>> continuation);
}
