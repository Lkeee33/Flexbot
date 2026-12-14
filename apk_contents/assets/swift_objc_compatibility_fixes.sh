#!/bin/bash

set -e

# script for ensuring compatibility of the Djinni-generated ObjC types with Swift
# Must be run after Djinni-generated source is created

# ANKListenerContainer methods are all renamed to add(_:) and remove(_:) when viewed by Swift.  Add an explicit NS_SWIFT_NAME for compatibility

ANKListenerContainer_RELATIVE_PATH=src/NavigationCppSDK/gen/objc/ANKListenerContainer.h
sed s"/- (void)\([^:]*\):(\([^)]*\))listener;$/- (void)\1:(\2)listener NS_SWIFT_NAME(\1(_:));/" "$ANKListenerContainer_RELATIVE_PATH" > __so_tmp;
mv __so_tmp "$ANKListenerContainer_RELATIVE_PATH"
