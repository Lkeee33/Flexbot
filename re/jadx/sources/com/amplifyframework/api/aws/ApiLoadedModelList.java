package com.amplifyframework.api.aws;

import com.amplifyframework.core.model.LoadedModelList;
import com.amplifyframework.core.model.Model;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiModelListTypes.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\b\u0000\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amplifyframework/api/aws/ApiLoadedModelList;", "M", "Lcom/amplifyframework/core/model/Model;", "Lcom/amplifyframework/core/model/LoadedModelList;", "items", "", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "aws-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ApiLoadedModelList<M extends Model> implements LoadedModelList<M> {
    private final List<M> items;

    /* JADX WARN: Multi-variable type inference failed */
    public ApiLoadedModelList(List<? extends M> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    @Override // com.amplifyframework.core.model.LoadedModelList
    public List<M> getItems() {
        return this.items;
    }
}
