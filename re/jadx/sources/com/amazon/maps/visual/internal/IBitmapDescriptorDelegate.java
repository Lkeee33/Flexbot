package com.amazon.maps.visual.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: IBitmapDescriptorDelegate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\rR\u0012\u0010\u0002\u001a\u00020\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/internal/IBitmapDescriptorDelegate;", "", "data", "getData", "()Ljava/lang/Object;", "bitmapSource", "Lcom/amazon/maps/visual/internal/IBitmapDescriptorDelegate$BitmapSource;", "getBitmapSource", "()Lcom/amazon/maps/visual/internal/IBitmapDescriptorDelegate$BitmapSource;", "id", "", "getId", "()Ljava/lang/String;", "BitmapSource", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IBitmapDescriptorDelegate {

    /* JADX INFO: compiled from: IBitmapDescriptorDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/maps/visual/internal/IBitmapDescriptorDelegate$BitmapSource;", "", "<init>", "(Ljava/lang/String;I)V", "BITMAP", "RSRC_ID", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum BitmapSource {
        BITMAP,
        RSRC_ID;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<BitmapSource> getEntries() {
            return $ENTRIES;
        }
    }

    BitmapSource getBitmapSource();

    Object getData();

    String getId();
}
