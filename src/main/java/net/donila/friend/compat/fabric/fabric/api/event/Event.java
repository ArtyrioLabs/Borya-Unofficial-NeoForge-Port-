package net.donila.friend.compat.fabric.fabric.api.event;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

public final class Event<T> {
    private final List<T> listeners = new CopyOnWriteArrayList<>();
    private final T invoker;

    public Event(Function<List<T>, T> invokerFactory) {
        this.invoker = invokerFactory.apply(listeners);
    }

    public void register(T listener) {
        listeners.add(listener);
    }

    public T invoker() {
        return invoker;
    }

    public List<T> listeners() {
        return listeners;
    }
}
