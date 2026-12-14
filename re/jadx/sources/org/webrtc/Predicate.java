package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
public interface Predicate<T> {
    default Predicate<T> and(final Predicate<? super T> predicate) {
        return new Predicate<T>() { // from class: org.webrtc.Predicate.2
            @Override // org.webrtc.Predicate
            public boolean test(T t2) {
                return Predicate.this.test(t2) && predicate.test(t2);
            }
        };
    }

    default Predicate<T> negate() {
        return new Predicate<T>() { // from class: org.webrtc.Predicate.3
            @Override // org.webrtc.Predicate
            public boolean test(T t2) {
                return !Predicate.this.test(t2);
            }
        };
    }

    default Predicate<T> or(final Predicate<? super T> predicate) {
        return new Predicate<T>() { // from class: org.webrtc.Predicate.1
            @Override // org.webrtc.Predicate
            public boolean test(T t2) {
                return Predicate.this.test(t2) || predicate.test(t2);
            }
        };
    }

    boolean test(T t2);
}
