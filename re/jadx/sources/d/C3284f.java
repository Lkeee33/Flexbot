package d;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3284f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f7791d;

    public C3284f(String id, String customerSystemUserId, String customerSystemName, ArrayList keys) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(customerSystemUserId, "customerSystemUserId");
        Intrinsics.checkNotNullParameter(customerSystemName, "customerSystemName");
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.f7788a = id;
        this.f7789b = customerSystemUserId;
        this.f7790c = customerSystemName;
        this.f7791d = keys;
    }
}
