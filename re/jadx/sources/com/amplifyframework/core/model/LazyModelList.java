package com.amplifyframework.core.model;

import com.amplifyframework.AmplifyException;
import com.amplifyframework.core.Consumer;
import com.amplifyframework.core.model.Model;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ModelList.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003J \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\bJ*\u0010\u0004\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u000bH&J4\u0010\u0004\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u000bH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amplifyframework/core/model/LazyModelList;", "M", "Lcom/amplifyframework/core/model/Model;", "Lcom/amplifyframework/core/model/ModelList;", "fetchPage", "Lcom/amplifyframework/core/model/ModelPage;", "paginationToken", "Lcom/amplifyframework/core/model/PaginationToken;", "(Lcom/amplifyframework/core/model/PaginationToken;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onSuccess", "Lcom/amplifyframework/core/Consumer;", "onError", "Lcom/amplifyframework/AmplifyException;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LazyModelList<M extends Model> extends ModelList<M> {

    /* JADX INFO: compiled from: ModelList.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object fetchPage$default(LazyModelList lazyModelList, PaginationToken paginationToken, Continuation continuation, int i2, Object obj) throws AmplifyException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchPage");
        }
        if ((i2 & 1) != 0) {
            paginationToken = null;
        }
        return lazyModelList.fetchPage(paginationToken, continuation);
    }

    /* synthetic */ Object fetchPage(PaginationToken paginationToken, Continuation continuation) throws AmplifyException;

    void fetchPage(Consumer<ModelPage<M>> onSuccess, Consumer<AmplifyException> onError);

    void fetchPage(PaginationToken paginationToken, Consumer<ModelPage<M>> onSuccess, Consumer<AmplifyException> onError);
}
