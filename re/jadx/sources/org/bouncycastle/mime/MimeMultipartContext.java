package org.bouncycastle.mime;

import java.io.IOException;

/* JADX INFO: loaded from: classes21.dex */
public interface MimeMultipartContext extends MimeContext {
    MimeContext createContext(int i2) throws IOException;
}
