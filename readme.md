# Infinispan Cache Listener

A custom Infinispan module that automatically registers cache listeners to monitor cache events.

## Overview

This project demonstrates how to create a custom Infinispan module that registers cache listeners to monitor various cache events such as entry creation, modification, removal, and expiration. The module is specifically configured to monitor a cache named "user-cache".

## Requirements

- Java 21
- Maven 3.x
- Infinispan 16.0.1

## Installation

1. Clone the repository:
   ```
   git clone https://github.com/edwin/infinispan-cache-listener.git
   cd infinispan-cache-listener
   ```

2. Build the project:
   ```
   mvn clean package
   ```

3. The built JAR file will be available in the `target` directory.

4. Copy `infinispan-cache-listener-1.0.0.jar` into `${INFINISPAN_HOME}/server/lib`

## Features

The module provides the following features:

1. **Automatic Listener Registration**: The module automatically registers the `HelloWorldListener` to all caches when they start but only print logs when events happen in `user-cache`.

2. **Event Monitoring**: The listener monitors the following cache events:
   - Entry creation
   - Entry modification
   - Entry removal
   - Entry expiration

## Author

Muhammad Edwin < edwin at redhat dot com >
