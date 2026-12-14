package com.scandit.datacapture.core.internal.module.utils;

import java.io.File;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes19.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f6928a = LazyKt.lazy(a.f6927a);

    public static final String a() {
        try {
            byte[] bytes = FilesKt__FileReadWriteKt.readBytes(new File("/proc/self/cmdline"));
            ArrayList arrayList = new ArrayList();
            for (byte b2 : bytes) {
                if (b2 == 0) {
                    break;
                }
                arrayList.add(Byte.valueOf(b2));
            }
            return new String(CollectionsKt___CollectionsKt.toByteArray(arrayList), Charsets.UTF_8);
        } catch (Exception unused) {
            return "";
        }
    }
}
