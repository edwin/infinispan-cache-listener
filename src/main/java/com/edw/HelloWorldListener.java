package com.edw;

import org.infinispan.notifications.Listener;
import org.infinispan.notifications.cachelistener.annotation.*;
import org.infinispan.notifications.cachelistener.event.*;

/**
 * <pre>
 *  com.edw.HelloWorldListener
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 18 Nov 2025 22:31
 */
@Listener(clustered = true, observation = Listener.Observation.POST)
public class HelloWorldListener {

    @CacheEntryCreated
    public void entryCreated(CacheEntryCreatedEvent<Object, Object> event) {
        if (!event.isPre()) {
            System.out.println("entryCreated");
        }
    }

    @CacheEntryModified
    public void entryModified(CacheEntryModifiedEvent<String, String> event) {
        if (!event.isPre()) {
            System.out.println("entryModified");
        }
    }

    @CacheEntryRemoved
    public void entryRemoved(CacheEntryRemovedEvent<String, String> event) {
        if (!event.isPre()) {
            System.out.println("entryRemoved");
        }
    }

}