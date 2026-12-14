package com.scandit.datacapture.core.internal.sdk.ui.overlay;

import androidx.exifinterface.media.ExifInterface;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/ui/overlay/TrackedObjectAugmenterDataStore;", ExifInterface.GPS_DIRECTION_TRUE, "", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class TrackedObjectAugmenterDataStore<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f7281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f7282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f7283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f7284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f7285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ReentrantReadWriteLock f7286f;

    public TrackedObjectAugmenterDataStore() {
        this(null);
    }

    public TrackedObjectAugmenterDataStore(Object obj) {
        LinkedHashSet activeIdentifiers = new LinkedHashSet();
        LinkedHashMap augmentations = new LinkedHashMap();
        LinkedHashMap viewOverrideMap = new LinkedHashMap();
        LinkedHashMap anchorOverrideMap = new LinkedHashMap();
        LinkedHashMap offsetOverrideMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(activeIdentifiers, "activeIdentifiers");
        Intrinsics.checkNotNullParameter(augmentations, "augmentations");
        Intrinsics.checkNotNullParameter(viewOverrideMap, "viewOverrideMap");
        Intrinsics.checkNotNullParameter(anchorOverrideMap, "anchorOverrideMap");
        Intrinsics.checkNotNullParameter(offsetOverrideMap, "offsetOverrideMap");
        this.f7281a = activeIdentifiers;
        this.f7282b = augmentations;
        this.f7283c = viewOverrideMap;
        this.f7284d = anchorOverrideMap;
        this.f7285e = offsetOverrideMap;
        this.f7286f = new ReentrantReadWriteLock(true);
    }

    public final void withWriteLock(Function1<? super TrackedObjectAugmenterWriteData<T>, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ReentrantReadWriteLock reentrantReadWriteLock = this.f7286f;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i3 = 0; i3 < readHoldCount; i3++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            block.invoke(new TrackedObjectAugmenterWriteData(this.f7281a, this.f7282b, this.f7283c, this.f7284d, this.f7285e));
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < readHoldCount) {
                lock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }
}
