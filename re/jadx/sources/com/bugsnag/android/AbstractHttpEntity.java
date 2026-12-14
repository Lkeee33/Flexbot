package com.bugsnag.android;

import androidx.annotation.Nullable;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes27.dex */
public abstract class AbstractHttpEntity {

    @Nullable
    public String body;
    public final LinkedHashMap headers = new LinkedHashMap();
    public long bodyLength = -1;
}
