package io.ktor.client.statement;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import io.ktor.util.reflect.TypeInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpResponsePipeline.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class HttpResponseContainer {
    public final TypeInfo expectedType;
    public final Object response;

    public HttpResponseContainer(TypeInfo expectedType, Object response) {
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        Intrinsics.checkNotNullParameter(response, "response");
        this.expectedType = expectedType;
        this.response = response;
    }

    public static HttpResponseContainer copy$default(HttpResponseContainer httpResponseContainer, TypeInfo expectedType, Object response, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            expectedType = httpResponseContainer.expectedType;
        }
        if ((i2 & 2) != 0) {
            response = httpResponseContainer.response;
        }
        httpResponseContainer.getClass();
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        Intrinsics.checkNotNullParameter(response, "response");
        return new HttpResponseContainer(expectedType, response);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpResponseContainer)) {
            return false;
        }
        HttpResponseContainer httpResponseContainer = (HttpResponseContainer) obj;
        return Intrinsics.areEqual(this.expectedType, httpResponseContainer.expectedType) && Intrinsics.areEqual(this.response, httpResponseContainer.response);
    }

    public final int hashCode() {
        return this.response.hashCode() + (this.expectedType.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HttpResponseContainer(expectedType=");
        sb.append(this.expectedType);
        sb.append(", response=");
        return MinervaWrapper$$ExternalSyntheticLambda4.m(sb, this.response, ')');
    }
}
