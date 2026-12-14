package com.amplifyframework.core.model.query;

import androidx.annotation.NonNull;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import androidx.core.util.ObjectsCompat;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class QueryPaginationInput {
    public static final int DEFAULT_LIMIT = 100;
    private final int limit;
    private final int page;

    public QueryPaginationInput(int i2, int i3) {
        this.page = i2;
        this.limit = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryPaginationInput)) {
            return false;
        }
        QueryPaginationInput queryPaginationInput = (QueryPaginationInput) obj;
        return this.page == queryPaginationInput.page && this.limit == queryPaginationInput.limit;
    }

    public int getLimit() {
        return this.limit;
    }

    public int getPage() {
        return this.page;
    }

    public int hashCode() {
        return ObjectsCompat.hash(Integer.valueOf(this.page), Integer.valueOf(this.limit));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QueryPaginationInput{page=");
        sb.append(this.page);
        sb.append(", limit=");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.limit, AbstractJsonLexerKt.END_OBJ);
    }

    public QueryPaginationInput withLimit(@NonNull Integer num) {
        return new QueryPaginationInput(this.page, num.intValue());
    }
}
