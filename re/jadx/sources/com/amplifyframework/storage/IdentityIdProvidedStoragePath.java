package com.amplifyframework.storage;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.annotations.InternalAmplifyApi;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StoragePath.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004HÂ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u000f\u001a\u00020\u00002\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004HÀ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/amplifyframework/storage/IdentityIdProvidedStoragePath;", "Lcom/amplifyframework/storage/StoragePath;", "Lkotlin/Function1;", "", "Lcom/amplifyframework/storage/IdentityIdPathResolver;", "identityIdPathResolver", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "component1", "()Lkotlin/jvm/functions/Function1;", "identityId", "resolvePath", "(Ljava/lang/String;)Ljava/lang/String;", "copy$core_release", "(Lkotlin/jvm/functions/Function1;)Lcom/amplifyframework/storage/IdentityIdProvidedStoragePath;", "copy", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function1;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityIdProvidedStoragePath extends StoragePath {
    private final Function1<String, String> identityIdPathResolver;

    /* JADX WARN: Multi-variable type inference failed */
    public IdentityIdProvidedStoragePath(Function1<? super String, String> identityIdPathResolver) {
        Intrinsics.checkNotNullParameter(identityIdPathResolver, "identityIdPathResolver");
        this.identityIdPathResolver = identityIdPathResolver;
    }

    private final Function1<String, String> component1() {
        return this.identityIdPathResolver;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IdentityIdProvidedStoragePath copy$core_release$default(IdentityIdProvidedStoragePath identityIdProvidedStoragePath, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            function1 = identityIdProvidedStoragePath.identityIdPathResolver;
        }
        return identityIdProvidedStoragePath.copy$core_release(function1);
    }

    public final IdentityIdProvidedStoragePath copy$core_release(Function1<? super String, String> identityIdPathResolver) {
        Intrinsics.checkNotNullParameter(identityIdPathResolver, "identityIdPathResolver");
        return new IdentityIdProvidedStoragePath(identityIdPathResolver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IdentityIdProvidedStoragePath) && Intrinsics.areEqual(this.identityIdPathResolver, ((IdentityIdProvidedStoragePath) other).identityIdPathResolver);
    }

    public int hashCode() {
        return this.identityIdPathResolver.hashCode();
    }

    @InternalAmplifyApi
    public final String resolvePath(String identityId) {
        Intrinsics.checkNotNullParameter(identityId, "identityId");
        return this.identityIdPathResolver.invoke(identityId);
    }

    public String toString() {
        return "IdentityIdProvidedStoragePath(identityIdPathResolver=" + this.identityIdPathResolver + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
