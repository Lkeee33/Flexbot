package com.amazon.rabbit.android.texttranslation.business;

import com.amazon.rabbit.android.texttranslation.business.model.CachedTranslateResult;
import com.amazon.rabbit.android.texttranslation.business.model.TranslateTextResponse;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TextTranslationDao.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H¦@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H¦@¢\u0006\u0002\u0010\u0012J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H¦@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0015\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\n¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/TextTranslationDao;", "", "configure", "", "daoConfiguration", "Lcom/amazon/rabbit/android/texttranslation/business/TextTranslationDaoConfiguration;", "getCachedTranslations", "", "", "Lcom/amazon/rabbit/android/texttranslation/business/model/CachedTranslateResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTranslationRequests", "results", "Lcom/amazon/rabbit/android/texttranslation/business/model/TranslateTextResponse;", "(Lcom/amazon/rabbit/android/texttranslation/business/model/TranslateTextResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFirstReadTime", "ids", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pruneTranslationsForStaleEntityIds", "entityIdsToKeep", "deleteAll", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TextTranslationDao {
    void configure(TextTranslationDaoConfiguration daoConfiguration);

    Object deleteAll(Continuation<? super Unit> continuation);

    Object getCachedTranslations(Continuation<? super Map<String, CachedTranslateResult>> continuation);

    Object pruneTranslationsForStaleEntityIds(List<String> list, Continuation<? super List<String>> continuation);

    Object updateFirstReadTime(List<String> list, Continuation<? super Unit> continuation);

    Object updateTranslationRequests(TranslateTextResponse translateTextResponse, Continuation<? super Unit> continuation);
}
