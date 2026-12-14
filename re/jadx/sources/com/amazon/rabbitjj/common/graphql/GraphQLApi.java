package com.amazon.rabbitjj.common.graphql;

import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: compiled from: GraphQLApi.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/common/graphql/GraphQLApi;", "", "executeGraphQL", "Lretrofit2/Call;", "Lokhttp3/ResponseBody;", "request", "Lcom/amazon/rabbitjj/common/graphql/GraphQLRequest;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GraphQLApi {
    @POST("graphql")
    Call<ResponseBody> executeGraphQL(@Body GraphQLRequest request);
}
