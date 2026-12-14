package io.ktor.utils.io;

import kotlin.Deprecated;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: Coroutines.kt */
/* JADX INFO: loaded from: classes19.dex */
@Deprecated
public interface ReaderJob extends Job {
    ByteChannel getChannel$1();
}
