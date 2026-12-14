package com.amazon.identity.auth.device;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Timer f2149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2151c;

    public nc() {
        this(new Timer());
    }

    public nc(Timer timer) {
        this.f2149a = timer;
        this.f2150b = false;
        this.f2151c = false;
    }

    public final synchronized void a() {
        this.f2149a.cancel();
        this.f2150b = true;
    }

    public final synchronized void a(TimerTask timerTask, long j2) {
        o7.b("TaskScheduler", "Schedule a delayed task");
        if (this.f2150b) {
            o7.b("TaskScheduler", "The timer has been canceled, skip scheduling");
        } else {
            this.f2149a.schedule(timerTask, j2);
        }
    }

    public final synchronized boolean b() {
        return this.f2151c;
    }

    public final synchronized void c() {
        this.f2151c = true;
    }
}
