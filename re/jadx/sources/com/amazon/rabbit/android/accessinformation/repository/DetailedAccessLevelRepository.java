package com.amazon.rabbit.android.accessinformation.repository;

import com.amazon.rabbit.android.accessinformation.api.model.DetailedAccessLevel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DetailedAccessLevelRepository.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H¦@¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/repository/DetailedAccessLevelRepository;", "", "getDetailedAccessLevel", "Lkotlin/Result;", "Lcom/amazon/rabbit/android/accessinformation/api/model/DetailedAccessLevel;", "substopKeys", "", "", "getDetailedAccessLevel-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DetailedAccessLevelRepository {
    /* JADX INFO: renamed from: getDetailedAccessLevel-gIAlu-s, reason: not valid java name */
    Object mo16033getDetailedAccessLevelgIAlus(List<String> list, Continuation<? super Result<DetailedAccessLevel>> continuation);
}
