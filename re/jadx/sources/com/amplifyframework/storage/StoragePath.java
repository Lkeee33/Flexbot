package com.amplifyframework.storage;

import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StoragePath.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amplifyframework/storage/StoragePath;", "", "<init>", "()V", "Companion", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class StoragePath {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: StoragePath.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00062\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tj\u0002`\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/amplifyframework/storage/StoragePath$Companion;", "", "<init>", "()V", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "Lcom/amplifyframework/storage/StoragePath;", "fromString", "(Ljava/lang/String;)Lcom/amplifyframework/storage/StoragePath;", "Lkotlin/Function1;", "Lcom/amplifyframework/storage/IdentityIdPathResolver;", "identityIdPathResolver", "fromIdentityId", "(Lkotlin/jvm/functions/Function1;)Lcom/amplifyframework/storage/StoragePath;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final StoragePath fromIdentityId(Function1<? super String, String> identityIdPathResolver) {
            Intrinsics.checkNotNullParameter(identityIdPathResolver, "identityIdPathResolver");
            return new IdentityIdProvidedStoragePath(identityIdPathResolver);
        }

        @JvmStatic
        public final StoragePath fromString(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new StringStoragePath(path);
        }
    }

    @JvmStatic
    public static final StoragePath fromIdentityId(Function1<? super String, String> function1) {
        return INSTANCE.fromIdentityId(function1);
    }

    @JvmStatic
    public static final StoragePath fromString(String str) {
        return INSTANCE.fromString(str);
    }
}
