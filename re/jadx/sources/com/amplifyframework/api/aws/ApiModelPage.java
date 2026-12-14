package com.amplifyframework.api.aws;

import com.amplifyframework.core.model.Model;
import com.amplifyframework.core.model.ModelPage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiModelListTypes.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/amplifyframework/api/aws/ApiModelPage;", "M", "Lcom/amplifyframework/core/model/Model;", "Lcom/amplifyframework/core/model/ModelPage;", "items", "", LazyTypeDeserializersKt.NEXT_TOKEN_KEY, "Lcom/amplifyframework/api/aws/ApiPaginationToken;", "<init>", "(Ljava/util/List;Lcom/amplifyframework/api/aws/ApiPaginationToken;)V", "getItems", "()Ljava/util/List;", "getNextToken", "()Lcom/amplifyframework/api/aws/ApiPaginationToken;", "aws-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ApiModelPage<M extends Model> implements ModelPage<M> {
    private final List<M> items;
    private final ApiPaginationToken nextToken;

    /* JADX WARN: Multi-variable type inference failed */
    public ApiModelPage(List<? extends M> items, ApiPaginationToken apiPaginationToken) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.nextToken = apiPaginationToken;
    }

    @Override // com.amplifyframework.core.model.ModelPage
    public boolean getHasNextPage() {
        return super.getHasNextPage();
    }

    @Override // com.amplifyframework.core.model.ModelPage
    public List<M> getItems() {
        return this.items;
    }

    @Override // com.amplifyframework.core.model.ModelPage
    public ApiPaginationToken getNextToken() {
        return this.nextToken;
    }
}
