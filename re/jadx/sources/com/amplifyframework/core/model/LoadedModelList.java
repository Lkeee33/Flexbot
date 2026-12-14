package com.amplifyframework.core.model;

import com.amplifyframework.core.model.Model;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModelList.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amplifyframework/core/model/LoadedModelList;", "M", "Lcom/amplifyframework/core/model/Model;", "Lcom/amplifyframework/core/model/ModelList;", "items", "", "getItems", "()Ljava/util/List;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LoadedModelList<M extends Model> extends ModelList<M> {
    List<M> getItems();
}
