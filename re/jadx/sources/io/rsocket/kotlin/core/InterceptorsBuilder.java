package io.rsocket.kotlin.core;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: InterceptorsBuilder.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/rsocket/kotlin/core/InterceptorsBuilder;", "", "<init>", "()V", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class InterceptorsBuilder {
    public final ArrayList requesters = new ArrayList();
    public final ArrayList responders = new ArrayList();
    public final ArrayList connections = new ArrayList();
    public final ArrayList acceptors = new ArrayList();
}
