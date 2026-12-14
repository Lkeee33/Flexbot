package org.maplibre.android.module.loader;

import org.maplibre.android.LibraryLoader;

/* JADX INFO: loaded from: classes21.dex */
public class LibraryLoaderProviderImpl {

    public static class SystemLibraryLoader extends LibraryLoader {
        private SystemLibraryLoader() {
        }

        public /* synthetic */ SystemLibraryLoader(int i2) {
            this();
        }

        @Override // org.maplibre.android.LibraryLoader
        public final void load$1() {
            System.loadLibrary("maplibre");
        }
    }
}
