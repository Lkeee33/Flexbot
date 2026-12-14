package com.amazon.ion.impl;

import com.amazon.ion.IonCatalog;
import com.amazon.ion.IonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
public interface _Private_IonWriter extends IonWriter {
    IonCatalog getCatalog();

    int getDepth();

    boolean isFieldNameSet();

    boolean isStreamCopyOptimized();

    void writeIonVersionMarker() throws IOException;
}
