package com.scandit.datacapture.id.internal.sdk.init;

import android.content.Context;
import com.scandit.datacapture.core.internal.sdk.init.EmptyContentProvider;
import kotlin.Metadata;

/* JADX INFO: compiled from: IdLibraryLoaderContentProvider.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/internal/sdk/init/IdLibraryLoaderContentProvider;", "Lcom/scandit/datacapture/core/internal/sdk/init/EmptyContentProvider;", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IdLibraryLoaderContentProvider extends EmptyContentProvider {
    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            return true;
        }
        IdLibraryLoader.ensureInitialized(context);
        return true;
    }
}
