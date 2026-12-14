package org.maplibre.android;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
public final class MapStrictModeException extends RuntimeException {
    public MapStrictModeException(String str) {
        super(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Map detected an error that would fail silently otherwise: ", str));
    }
}
