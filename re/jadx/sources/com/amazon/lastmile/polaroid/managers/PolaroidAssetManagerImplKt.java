package com.amazon.lastmile.polaroid.managers;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: PolaroidAssetManagerImpl.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000*\n\u0010\u0000\"\u00020\u00012\u00020\u0001¨\u0006\u0006"}, d2 = {"PolaroidAssetService", "Lcom/amazon/lastmile/mobile/cache/AssetService;", "photoId", "", "id", "groupId", "polaroid-shared-internal.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PolaroidAssetManagerImplKt {
    public static final String photoId(String id, String groupId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        if (!StringsKt__StringsJVMKt.startsWith$default(id, groupId, false, 2, null)) {
            return id;
        }
        String strSubstring = id.substring(groupId.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
