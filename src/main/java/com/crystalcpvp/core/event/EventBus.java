package com.crystalcpvp.core.event;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

/**
 * Event bus don gian theo kieu publish/subscribe. Cac Mixin se post() su kien
 * khi hook vao client, cac Module/GUI dang ky subscribe() de nhan.
 */
public final class EventBus {

    private static final EventBus INSTANCE = new EventBus();

    private final Map<Class<?>, List<Consumer<?>>> listeners = new HashMap<>();

    private EventBus() {}

    public static EventBus get() {
        return INSTANCE;
    }

    public <T> void subscribe(Class<T> eventType, Consumer<T> listener) {
        listeners.computeIfAbsent(eventType, k -> new CopyOnWriteArrayList<>()).add(listener);
    }

    @SuppressWarnings("unchecked")
    public <T> void post(T event) {
        List<Consumer<?>> subscribed = listeners.get(event.getClass());
        if (subscribed == null) return;
        for (Consumer<?> listener : subscribed) {
            ((Consumer<T>) listener).accept(event);
        }
    }
}
