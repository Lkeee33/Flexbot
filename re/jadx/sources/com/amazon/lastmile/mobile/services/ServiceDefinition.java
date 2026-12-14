package com.amazon.lastmile.mobile.services;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.lastmile.mobile.services.Service;
import com.amazon.lastmile.mobile.services.rpc.RpcChannel;
import com.amazon.lastmile.mobile.services.rpc.RpcMethod;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Service.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003BG\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R%\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00028\u00000\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/lastmile/mobile/services/ServiceDefinition;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/lastmile/mobile/services/Service;", "", "name", "", "version", "", "methods", "", "Lcom/amazon/lastmile/mobile/services/rpc/RpcMethod;", "createClient", "Lkotlin/Function2;", "Lcom/amazon/lastmile/mobile/services/rpc/RpcChannel;", "<init>", "(Ljava/lang/String;ILjava/util/Map;Lkotlin/jvm/functions/Function2;)V", "getName", "()Ljava/lang/String;", "getVersion", "()I", "getMethods", "()Ljava/util/Map;", "getCreateClient", "()Lkotlin/jvm/functions/Function2;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ServiceDefinition<T extends Service> {
    private final Function2<RpcChannel, Integer, T> createClient;
    private final Map<String, RpcMethod> methods;
    private final String name;
    private final int version;

    /* JADX WARN: Multi-variable type inference failed */
    public ServiceDefinition(String name, int i2, Map<String, ? extends RpcMethod> methods, Function2<? super RpcChannel, ? super Integer, ? extends T> createClient) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(createClient, "createClient");
        this.name = name;
        this.version = i2;
        this.methods = methods;
        this.createClient = createClient;
    }

    public final Function2<RpcChannel, Integer, T> getCreateClient() {
        return this.createClient;
    }

    public final Map<String, RpcMethod> getMethods() {
        return this.methods;
    }

    public final String getName() {
        return this.name;
    }

    public final int getVersion() {
        return this.version;
    }
}
