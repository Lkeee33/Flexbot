package io.reactivex.rxjava3.observers;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.annotations.Nullable;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.functions.Predicate;
import io.reactivex.rxjava3.internal.functions.Functions;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import io.reactivex.rxjava3.internal.util.VolatileSizeArrayList;
import io.reactivex.rxjava3.observers.BaseTestConsumer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes20.dex */
public abstract class BaseTestConsumer<T, U extends BaseTestConsumer<T, U>> {
    protected boolean checkSubscriptionOnce;
    protected long completions;
    protected Thread lastThread;
    protected CharSequence tag;
    protected boolean timeout;
    protected final List<T> values = new VolatileSizeArrayList();
    protected final List<Throwable> errors = new VolatileSizeArrayList();
    protected final CountDownLatch done = new CountDownLatch(1);

    @NonNull
    private U assertError(@NonNull Predicate<Throwable> predicate, boolean z2) {
        int size = this.errors.size();
        if (size == 0) {
            throw fail("No errors");
        }
        Iterator<Throwable> it = this.errors.iterator();
        while (it.hasNext()) {
            try {
                if (predicate.test(it.next())) {
                    if (size == 1) {
                        return this;
                    }
                    if (z2) {
                        throw fail("Error present but other errors as well");
                    }
                    throw fail("One error passed the predicate but other errors are present as well");
                }
            } catch (Throwable th) {
                throw ExceptionHelper.wrapOrThrow(th);
            }
        }
        if (z2) {
            throw fail("Error not present");
        }
        throw fail("No error(s) passed the predicate");
    }

    @NonNull
    public static String valueAndClass(@Nullable Object obj) {
        if (obj == null) {
            return "null";
        }
        return obj + " (class: " + obj.getClass().getSimpleName() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @NonNull
    public final U assertComplete() {
        long j2 = this.completions;
        if (j2 == 0) {
            throw fail("Not completed");
        }
        if (j2 <= 1) {
            return this;
        }
        throw fail("Multiple completions: " + j2);
    }

    @NonNull
    public final U assertEmpty() {
        return (U) assertSubscribed().assertNoValues().assertNoErrors().assertNotComplete();
    }

    @NonNull
    public final U assertError(@NonNull Predicate<Throwable> predicate) {
        return (U) assertError(predicate, false);
    }

    @NonNull
    public final U assertError(@NonNull Class<? extends Throwable> cls) {
        return (U) assertError(Functions.isInstanceOf(cls), true);
    }

    @NonNull
    public final U assertError(@NonNull Throwable th) {
        return (U) assertError(Functions.equalsWith(th), true);
    }

    @SafeVarargs
    @NonNull
    public final U assertFailure(@NonNull Class<? extends Throwable> cls, @NonNull T... tArr) {
        return (U) assertSubscribed().assertValues(tArr).assertError(cls).assertNotComplete();
    }

    @NonNull
    public final U assertNoErrors() {
        if (this.errors.size() == 0) {
            return this;
        }
        throw fail("Error(s) present: " + this.errors);
    }

    @NonNull
    public final U assertNoValues() {
        return (U) assertValueCount(0);
    }

    @NonNull
    public final U assertNotComplete() {
        long j2 = this.completions;
        if (j2 == 1) {
            throw fail("Completed!");
        }
        if (j2 <= 1) {
            return this;
        }
        throw fail("Multiple completions: " + j2);
    }

    @SafeVarargs
    @NonNull
    public final U assertResult(@NonNull T... tArr) {
        return (U) assertSubscribed().assertValues(tArr).assertNoErrors().assertComplete();
    }

    @NonNull
    public abstract U assertSubscribed();

    @NonNull
    public final U assertValue(@NonNull Predicate<T> predicate) {
        assertValueAt(0, (Predicate) predicate);
        if (this.values.size() <= 1) {
            return this;
        }
        throw fail("The first value passed the predicate but this consumer received more than one value");
    }

    @NonNull
    public final U assertValue(@NonNull T t2) {
        if (this.values.size() != 1) {
            throw fail("expected: " + valueAndClass(t2) + " but was: " + this.values);
        }
        T t3 = this.values.get(0);
        if (Objects.equals(t2, t3)) {
            return this;
        }
        throw fail("expected: " + valueAndClass(t2) + " but was: " + valueAndClass(t3));
    }

    @NonNull
    public final U assertValueAt(int i2, @NonNull Predicate<T> predicate) {
        int size = this.values.size();
        if (size == 0) {
            throw fail("No values");
        }
        if (i2 < 0 || i2 >= size) {
            throw fail(ExternalValue$$ExternalSyntheticOutline0.m("Index ", i2, " is out of range [0, ", size, CrashDetailKeys.CLOSED_PARENTHESIS));
        }
        T t2 = this.values.get(i2);
        try {
            if (predicate.test(t2)) {
                return this;
            }
            throw fail("Value " + valueAndClass(t2) + " at position " + i2 + " did not pass the predicate");
        } catch (Throwable th) {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    @NonNull
    public final U assertValueAt(int i2, @NonNull T t2) {
        int size = this.values.size();
        if (size == 0) {
            throw fail("No values");
        }
        if (i2 < 0 || i2 >= size) {
            throw fail(ExternalValue$$ExternalSyntheticOutline0.m("Index ", i2, " is out of range [0, ", size, CrashDetailKeys.CLOSED_PARENTHESIS));
        }
        T t3 = this.values.get(i2);
        if (Objects.equals(t2, t3)) {
            return this;
        }
        throw fail("expected: " + valueAndClass(t2) + " but was: " + valueAndClass(t3) + " at position " + i2);
    }

    @NonNull
    public final U assertValueCount(int i2) {
        int size = this.values.size();
        if (size == i2) {
            return this;
        }
        throw fail("Value counts differ; expected: " + i2 + " but was: " + size);
    }

    @NonNull
    public final U assertValueSequence(@NonNull Iterable<? extends T> iterable) {
        boolean zHasNext;
        boolean zHasNext2;
        Iterator<T> it = this.values.iterator();
        Iterator<? extends T> it2 = iterable.iterator();
        int i2 = 0;
        while (true) {
            zHasNext = it2.hasNext();
            zHasNext2 = it.hasNext();
            if (!zHasNext2 || !zHasNext) {
                break;
            }
            T next = it2.next();
            T next2 = it.next();
            if (!Objects.equals(next, next2)) {
                StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Values at position ", " differ; expected: ");
                sbM.append(valueAndClass(next));
                sbM.append(" but was: ");
                sbM.append(valueAndClass(next2));
                throw fail(sbM.toString());
            }
            i2++;
        }
        if (zHasNext2) {
            throw fail("More values received than expected (" + i2 + CrashDetailKeys.CLOSED_PARENTHESIS);
        }
        if (!zHasNext) {
            return this;
        }
        throw fail("Fewer values received than expected (" + i2 + CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @SafeVarargs
    @NonNull
    public final U assertValues(@NonNull T... tArr) {
        int size = this.values.size();
        if (size != tArr.length) {
            throw fail("Value count differs; expected: " + tArr.length + " " + Arrays.toString(tArr) + " but was: " + size + " " + this.values);
        }
        for (int i2 = 0; i2 < size; i2++) {
            T t2 = this.values.get(i2);
            T t3 = tArr[i2];
            if (!Objects.equals(t3, t2)) {
                StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Values at position ", " differ; expected: ");
                sbM.append(valueAndClass(t3));
                sbM.append(" but was: ");
                sbM.append(valueAndClass(t2));
                throw fail(sbM.toString());
            }
        }
        return this;
    }

    @SafeVarargs
    @NonNull
    public final U assertValuesOnly(@NonNull T... tArr) {
        return (U) assertSubscribed().assertValues(tArr).assertNoErrors().assertNotComplete();
    }

    @NonNull
    public final U await() throws InterruptedException {
        if (this.done.getCount() == 0) {
            return this;
        }
        this.done.await();
        return this;
    }

    public final boolean await(long j2, @NonNull TimeUnit timeUnit) throws InterruptedException {
        boolean z2 = this.done.getCount() == 0 || this.done.await(j2, timeUnit);
        this.timeout = !z2;
        return z2;
    }

    @NonNull
    public final U awaitCount(int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (System.currentTimeMillis() - jCurrentTimeMillis < 5000) {
            if (this.done.getCount() == 0 || this.values.size() >= i2) {
                return this;
            }
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e2) {
                throw new RuntimeException(e2);
            }
        }
        this.timeout = true;
        return this;
    }

    @NonNull
    public final U awaitDone(long j2, @NonNull TimeUnit timeUnit) {
        try {
            if (this.done.await(j2, timeUnit)) {
                return this;
            }
            this.timeout = true;
            dispose();
            return this;
        } catch (InterruptedException e2) {
            dispose();
            throw ExceptionHelper.wrapOrThrow(e2);
        }
    }

    public abstract void dispose();

    @NonNull
    public final AssertionError fail(@NonNull String str) {
        StringBuilder sb = new StringBuilder(str.length() + 64);
        sb.append(str);
        sb.append(" (latch = ");
        sb.append(this.done.getCount());
        sb.append(", values = ");
        sb.append(this.values.size());
        sb.append(", errors = ");
        sb.append(this.errors.size());
        sb.append(", completions = ");
        sb.append(this.completions);
        if (this.timeout) {
            sb.append(", timeout!");
        }
        if (isDisposed()) {
            sb.append(", disposed!");
        }
        CharSequence charSequence = this.tag;
        if (charSequence != null) {
            sb.append(", tag = ");
            sb.append(charSequence);
        }
        sb.append(')');
        AssertionError assertionError = new AssertionError(sb.toString());
        if (!this.errors.isEmpty()) {
            if (this.errors.size() == 1) {
                assertionError.initCause(this.errors.get(0));
                return assertionError;
            }
            assertionError.initCause(new CompositeException(this.errors));
        }
        return assertionError;
    }

    public abstract boolean isDisposed();

    @NonNull
    public final List<T> values() {
        return this.values;
    }

    @NonNull
    public final U withTag(@Nullable CharSequence charSequence) {
        this.tag = charSequence;
        return this;
    }
}
