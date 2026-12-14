package com.birbit.android.jobqueue.config;

import android.content.Context;
import com.birbit.android.jobqueue.DefaultQueueFactory;
import com.birbit.android.jobqueue.log.CustomLogger;
import com.birbit.android.jobqueue.log.JqLog;
import com.birbit.android.jobqueue.network.NetworkUtilImpl;
import com.birbit.android.jobqueue.timer.SystemTimer;

/* JADX INFO: loaded from: classes26.dex */
public class Configuration {
    public static final String DEFAULT_ID = "default_job_manager";
    public static final int DEFAULT_LOAD_FACTOR_PER_CONSUMER = 3;
    public static final int DEFAULT_THREAD_KEEP_ALIVE_SECONDS = 15;
    public static final int DEFAULT_THREAD_PRIORITY = 5;
    public static final int MAX_CONSUMER_COUNT = 5;
    public static final int MIN_CONSUMER_COUNT = 0;
    public Context appContext;
    public final int consumerKeepAlive;
    public CustomLogger customLogger;
    public final String id;
    public final int loadFactor;
    public int maxConsumerCount;
    public NetworkUtilImpl networkUtil;
    public DefaultQueueFactory queueFactory;
    public final int threadPriority;
    public SystemTimer timer;

    public static final class Builder {
    }

    private Configuration() {
        this.id = DEFAULT_ID;
        this.maxConsumerCount = 5;
        this.consumerKeepAlive = 15;
        this.loadFactor = 3;
        this.customLogger = new JqLog.ErrorLogger();
        this.threadPriority = 5;
    }

    public /* synthetic */ Configuration(int i2) {
        this();
    }
}
