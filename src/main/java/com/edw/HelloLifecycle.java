package com.edw;

import org.infinispan.configuration.cache.Configuration;
import org.infinispan.configuration.global.GlobalConfiguration;
import org.infinispan.factories.ComponentRegistry;
import org.infinispan.factories.GlobalComponentRegistry;
import org.infinispan.lifecycle.ModuleLifecycle;

/**
 * <pre>
 *  com.edw.HelloLifecycle
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 18 Nov 2025 22:31
 */
public class HelloLifecycle implements ModuleLifecycle {

    @Override
    public void cacheManagerStarted(GlobalComponentRegistry gcr) {
        System.out.println(">>> HelloLifecycle activated!");
    }

    @Override
    public void cacheManagerStarting(GlobalComponentRegistry gcr, GlobalConfiguration globalConfiguration) {
        System.out.println(">>> HelloLifecycle cacheManagerStarting!");
    }

    @Override
    public void cacheManagerStopping(GlobalComponentRegistry gcr) {
        System.out.println(">>> HelloLifecycle cacheManagerStarting!");
    }

    @Override
    public void cacheManagerStopped(GlobalComponentRegistry gcr) {
        System.out.println(">>> HelloLifecycle cacheManagerStarting!");
    }

    @Override
    public void cacheStarting(ComponentRegistry cr, Configuration configuration, String cacheName) {
        System.out.println(">>> HelloLifecycle cacheManagerStarting!");
    }

    @Override
    public void cacheStarted(ComponentRegistry cr, String cacheName) {
        System.out.println(">>> HelloLifecycle cacheManagerStarting!");
    }

    @Override
    public void cacheStopping(ComponentRegistry cr, String cacheName) {
        System.out.println(">>> HelloLifecycle cacheManagerStarting!");
    }

    @Override
    public void cacheStopped(ComponentRegistry cr, String cacheName) {
        System.out.println(">>> HelloLifecycle cacheManagerStarting!");
    }
}
