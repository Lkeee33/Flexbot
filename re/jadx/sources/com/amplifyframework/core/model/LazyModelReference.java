package com.amplifyframework.core.model;

import com.amplifyframework.AmplifyException;
import com.amplifyframework.core.Consumer;
import com.amplifyframework.core.NullableConsumer;
import com.amplifyframework.core.model.Model;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ModelReference.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00018\u0000H¦@¢\u0006\u0002\u0010\u0005J&\u0010\u0004\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amplifyframework/core/model/LazyModelReference;", "M", "Lcom/amplifyframework/core/model/Model;", "Lcom/amplifyframework/core/model/ModelReference;", "fetchModel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onSuccess", "Lcom/amplifyframework/core/NullableConsumer;", "onError", "Lcom/amplifyframework/core/Consumer;", "Lcom/amplifyframework/AmplifyException;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LazyModelReference<M extends Model> extends ModelReference<M> {
    /* synthetic */ Object fetchModel(Continuation continuation) throws AmplifyException;

    void fetchModel(NullableConsumer<M> onSuccess, Consumer<AmplifyException> onError);
}
