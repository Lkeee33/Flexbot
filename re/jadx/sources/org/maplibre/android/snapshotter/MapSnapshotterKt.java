package org.maplibre.android.snapshotter;

import android.text.Html;
import android.text.Spanned;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapSnapshotter.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class MapSnapshotterKt {
    public static final Spanned fromHTML(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return Html.fromHtml(source, 0);
    }
}
