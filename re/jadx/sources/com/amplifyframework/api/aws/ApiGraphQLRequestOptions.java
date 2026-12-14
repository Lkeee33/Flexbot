package com.amplifyframework.api.aws;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public final class ApiGraphQLRequestOptions implements GraphQLRequestOptions {
    private static final int DEFAULT_MAX_DEPTH = 2;
    private static final String ITEMS_KEY = "items";
    private static final String NEXT_TOKEN_KEY = "nextToken";
    private int maxDepth;

    public ApiGraphQLRequestOptions() {
        this.maxDepth = 2;
    }

    public ApiGraphQLRequestOptions(int i2) {
        this.maxDepth = i2;
    }

    @Override // com.amplifyframework.api.aws.GraphQLRequestOptions
    @NonNull
    public LeafSerializationBehavior leafSerializationBehavior() {
        return LeafSerializationBehavior.ALL_FIELDS;
    }

    @Override // com.amplifyframework.api.aws.GraphQLRequestOptions
    @NonNull
    public String listField() {
        return "items";
    }

    @Override // com.amplifyframework.api.aws.GraphQLRequestOptions
    public int maxDepth() {
        return this.maxDepth;
    }

    @Override // com.amplifyframework.api.aws.GraphQLRequestOptions
    @NonNull
    public List<String> modelMetaFields() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.amplifyframework.api.aws.GraphQLRequestOptions
    @NonNull
    public List<String> paginationFields() {
        return Collections.singletonList("nextToken");
    }
}
