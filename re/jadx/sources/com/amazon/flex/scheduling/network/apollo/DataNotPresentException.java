package com.amazon.flex.scheduling.network.apollo;

import androidx.compose.runtime.internal.StabilityInferred;
import com.apollographql.apollo3.exception.ApolloException;
import kotlin.Metadata;

/* JADX INFO: compiled from: ApolloExceptions.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/network/apollo/DataNotPresentException;", "Lcom/apollographql/apollo3/exception/ApolloException;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DataNotPresentException extends ApolloException {
    public static final DataNotPresentException INSTANCE = new DataNotPresentException();
    public static final int $stable = 8;

    private DataNotPresentException() {
        super(null, null, 3, null);
    }
}
