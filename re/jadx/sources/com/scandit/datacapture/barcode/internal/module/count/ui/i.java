package com.scandit.datacapture.barcode.internal.module.count.ui;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: loaded from: classes19.dex */
public final class i implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f4568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4571f;

    public i() {
        a aVar = this.f4568c;
        this.f4569d = aVar != null ? RangesKt___RangesKt.coerceAtMost(aVar.f4262e.getFloat("barcode-count-floating-shutter-x-location", aVar.f4258a), aVar.f4261d.getWidth() - aVar.f4260c) : 0.0f;
        a aVar2 = this.f4568c;
        this.f4570e = aVar2 != null ? RangesKt___RangesKt.coerceAtMost(aVar2.f4262e.getFloat("barcode-count-floating-shutter-y-location", aVar2.f4259b), aVar2.f4261d.getHeight() - aVar2.f4260c) : 0.0f;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float rawX;
        if (view == null || motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f4571f = System.currentTimeMillis();
            this.f4566a = view.getX() - motionEvent.getRawX();
            this.f4567b = view.getY() - motionEvent.getRawY();
            motionEvent.getRawX();
            motionEvent.getRawY();
        } else if (action != 1) {
            if (action == 2) {
                float rawY = 0.0f;
                if (motionEvent.getRawX() + this.f4566a < 0.0f) {
                    rawX = 0.0f;
                } else {
                    float rawX2 = motionEvent.getRawX() + this.f4566a + view.getWidth();
                    Object parent = view.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    rawX = rawX2 > ((float) ((View) parent).getWidth()) ? this.f4569d : motionEvent.getRawX() + this.f4566a;
                }
                this.f4569d = rawX;
                if (motionEvent.getRawY() + this.f4567b >= 0.0f) {
                    float rawY2 = motionEvent.getRawY() + this.f4567b + view.getHeight();
                    Object parent2 = view.getParent();
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                    rawY = rawY2 > ((float) ((View) parent2).getHeight()) ? this.f4570e : motionEvent.getRawY() + this.f4567b;
                }
                this.f4570e = rawY;
                view.setX(this.f4569d);
                view.setY(this.f4570e);
            }
        } else if (System.currentTimeMillis() - this.f4571f < 200) {
            view.performClick();
        } else {
            a aVar = this.f4568c;
            if (aVar != null) {
                aVar.f4262e.edit().putFloat("barcode-count-floating-shutter-x-location", this.f4569d).apply();
            }
            a aVar2 = this.f4568c;
            if (aVar2 != null) {
                aVar2.f4262e.edit().putFloat("barcode-count-floating-shutter-y-location", this.f4570e).apply();
            }
        }
        return true;
    }
}
