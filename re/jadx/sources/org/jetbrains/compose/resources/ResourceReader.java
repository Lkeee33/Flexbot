package org.jetbrains.compose.resources;

/* JADX INFO: compiled from: ResourceReader.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface ResourceReader {
    String getUri(String str);

    Object read(String str);

    Object readPart(String str, long j2, long j3);
}
