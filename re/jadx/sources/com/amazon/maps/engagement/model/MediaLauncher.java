package com.amazon.maps.engagement.model;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MediaLauncher.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u001c\u0010\u0004\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00030\u0005H&J&\u0010\b\u001a\u00020\u00032\u001c\u0010\u0004\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00030\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/engagement/model/MediaLauncher;", "", "onLaunchCamera", "", "onImageReceived", "Lkotlin/Function2;", "Landroid/net/Uri;", "Lcom/amazon/maps/engagement/model/MediaMetadata;", "onLaunchGallery", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MediaLauncher {
    void onLaunchCamera(Function2<? super Uri, ? super MediaMetadata, Unit> onImageReceived);

    void onLaunchGallery(Function2<? super Uri, ? super MediaMetadata, Unit> onImageReceived);
}
