package com.amazon.flex.scheduling.network.apollo;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.api.MAPWebViewEventHelper;
import com.apollographql.apollo3.api.Error;
import com.apollographql.apollo3.exception.ApolloException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApolloExceptions.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/flex/scheduling/network/apollo/GraphQLException;", "Lcom/apollographql/apollo3/exception/ApolloException;", MAPWebViewEventHelper.KEY_ERRORS, "", "Lcom/apollographql/apollo3/api/Error;", "<init>", "(Ljava/util/List;)V", "getErrors", "()Ljava/util/List;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class GraphQLException extends ApolloException {
    public static final int $stable = 8;
    private final List<Error> errors;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraphQLException(List<Error> errors) {
        super(null, null, 3, null);
        Intrinsics.checkNotNullParameter(errors, "errors");
        this.errors = errors;
    }

    public final List<Error> getErrors() {
        return this.errors;
    }
}
