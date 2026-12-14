package com.amazon.rabbit.android.accessinformation.repository;

import com.amazon.rabbit.lasthundredyards.models.Substop;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: LhySubstopRepository.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0004\b\r\u0010\nJ*\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0004\b\u000f\u0010\n¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/repository/LhySubstopRepository;", "", "getSubstops", "Lkotlin/Result;", "", "Lcom/amazon/rabbit/lasthundredyards/models/Substop;", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", "", "getSubstops-gIAlu-s", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSubstopsWithMetadata", "Lcom/amazon/rabbit/android/accessinformation/repository/SubstopResolution;", "getSubstopsWithMetadata-gIAlu-s", "getLegacySubstops", "getLegacySubstops-gIAlu-s", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LhySubstopRepository {
    /* JADX INFO: renamed from: getLegacySubstops-gIAlu-s, reason: not valid java name */
    Object mo16037getLegacySubstopsgIAlus(Set<String> set, Continuation<? super Result<? extends List<? extends Substop>>> continuation);

    /* JADX INFO: renamed from: getSubstops-gIAlu-s, reason: not valid java name */
    Object mo16038getSubstopsgIAlus(Set<String> set, Continuation<? super Result<? extends List<? extends Substop>>> continuation);

    /* JADX INFO: renamed from: getSubstopsWithMetadata-gIAlu-s, reason: not valid java name */
    Object mo16039getSubstopsWithMetadatagIAlus(Set<String> set, Continuation<? super Result<SubstopResolution>> continuation);
}
