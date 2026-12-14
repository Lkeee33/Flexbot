package com.birbit.android.jobqueue;

import com.birbit.android.jobqueue.config.Configuration;
import com.birbit.android.jobqueue.messaging.MessageFactory;
import com.birbit.android.jobqueue.messaging.PriorityMessageQueue;
import com.birbit.android.jobqueue.messaging.message.AddJobMessage;
import com.birbit.android.jobqueue.messaging.message.SchedulerMessage;
import com.birbit.android.jobqueue.scheduling.SchedulerConstraint;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes26.dex */
public final class JobManager {
    public static final long MIN_DELAY_TO_USE_SCHEDULER_IN_MS = 30000;
    public static final long NETWORK_CHECK_INTERVAL = TimeUnit.MILLISECONDS.toNanos(10000);
    public static final long NOT_DELAYED_JOB_DELAY = Long.MIN_VALUE;
    public static final long NOT_RUNNING_SESSION_ID = Long.MIN_VALUE;
    public static final long NS_PER_MS = 1000000;
    public final Thread chefThread;
    public final JobManagerThread jobManagerThread;
    public final MessageFactory messageFactory;
    public final PriorityMessageQueue messageQueue;

    public JobManager(Configuration configuration) {
        MessageFactory messageFactory = new MessageFactory();
        this.messageFactory = messageFactory;
        PriorityMessageQueue priorityMessageQueue = new PriorityMessageQueue(messageFactory, configuration.timer);
        this.messageQueue = priorityMessageQueue;
        JobManagerThread jobManagerThread = new JobManagerThread(configuration, priorityMessageQueue, messageFactory);
        this.jobManagerThread = jobManagerThread;
        Thread thread = new Thread(jobManagerThread, "job-manager");
        this.chefThread = thread;
        thread.start();
    }

    public static void access$000(JobManager jobManager, SchedulerConstraint schedulerConstraint) {
        SchedulerMessage schedulerMessage = (SchedulerMessage) jobManager.messageFactory.obtain(SchedulerMessage.class);
        schedulerMessage.what = 1;
        schedulerMessage.constraint = schedulerConstraint;
        jobManager.messageQueue.post(schedulerMessage);
    }

    public static void access$100(JobManager jobManager, SchedulerConstraint schedulerConstraint) {
        SchedulerMessage schedulerMessage = (SchedulerMessage) jobManager.messageFactory.obtain(SchedulerMessage.class);
        schedulerMessage.what = 2;
        schedulerMessage.constraint = schedulerConstraint;
        jobManager.messageQueue.post(schedulerMessage);
    }

    public final void addJobInBackground(Job job) {
        AddJobMessage addJobMessage = (AddJobMessage) this.messageFactory.obtain(AddJobMessage.class);
        addJobMessage.job = job;
        this.messageQueue.post(addJobMessage);
    }
}
