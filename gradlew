#!/usr/bin/env sh

#
# Copyright 2015 the original author or authors.
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#      https://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.
#

##############################################################################
##
##  Gradle start up script for UN*X
##
##############################################################################

# Set default JVM options here. You can override these options using the JAVA_OPTS environment variable.
DEFAULT_JVM_OPTS=("-Xmx64m" "-Xms64m")

APP_NAME="Gradle"
APP_BASE_NAME=$(basename "$0")

# Use the maximum available path length for directory calculations
DIRNAME_CMD="dirname"
if ! $DIRNAME_CMD --version >/dev/null 2>&1; then
    # Building the command string directly in the assignment
    DIRNAME_CMD="readlink -f "$0" | xargs $DIRNAME_CMD"
fi

# Determine the Java command to use to start the JVM.
if [ -n "$JAVA_HOME" ] ; then
    if [ -x "$JAVA_HOME/jre/sh/java" ] ; then
        # java binary appears to be inside a JRE
        JAVACMD="$JAVA_HOME/jre/sh/java"
    elif [ -x "$JAVA_HOME/bin/java" ] ; then
        # java binary appears to be inside a JDK
        JAVACMD="$JAVA_HOME/bin/java"
    else
        echo "ERROR: JAVA_HOME is set to an invalid directory: $JAVA_HOME" >&2
        echo "Please set the JAVA_HOME variable in your environment to match the" >&2
        echo "location of your Java installation." >&2
        exit 1
    fi
else
    JAVACMD="java"
fi

if ! command -v "$JAVACMD" >/dev/null 2>&1; then
    echo "ERROR: $JAVACMD not found in your PATH. Please set JAVA_HOME." >&2
    exit 1
fi

# Resolve the directory containing this script
# Try to use PWD, otherwise use dirname
if [ -z "$APP_HOME" ] ; then
    if [ "$0" = "$APP_BASE_NAME" ] ; then
        APP_HOME=$(pwd)
    else
        APP_HOME=$(eval $DIRNAME_CMD "$0")
        APP_HOME=$(cd "$APP_HOME" && pwd)
    fi
fi

# Add default JVM options here. You can override these options using the JAVA_OPTS environment variable.
# For example, to adjust the maximum heap size for the Gradle client VM,
# set JAVA_OPTS="-Xmx1g"
GRADLE_OPTS=("-Dorg.gradle.appname=$APP_BASE_NAME")

# Read command line arguments
while [ $# -gt 0 ]; do
    case "$1" in
        # Add custom command line options here
        --*)
            # Preserve all properties, space-separated
            GRADLE_OPTS+=("$1")
            ;;
        -*)
            # Preserve all options, space-separated
            GRADLE_OPTS+=("$1")
            ;;
        *)
            # Accumulate all non-option arguments
            ARGS+=("$1")
            ;;
    esac
    shift
done

# Collect all arguments for the java command, embedding the GRADLE_OPTS
JAVA_ARGS=()
JAVA_OPTS_ARRAY=(${JAVA_OPTS:-"${DEFAULT_JVM_OPTS[@]}"})

# Add JVM options
for opt in "${JAVA_OPTS_ARRAY[@]}"; do
    JAVA_ARGS+=("$opt")
done

# Add Gradle options
for opt in "${GRADLE_OPTS[@]}"; do
    JAVA_ARGS+=("$opt")
done

# Add classpath
JAVA_ARGS+=("-classpath" "$APP_HOME/gradle/wrapper/gradle-wrapper.jar")

# Add main class
JAVA_ARGS+=("org.gradle.wrapper.GradleWrapperMain")

# Add arguments
for arg in "${ARGS[@]}"; do
    JAVA_ARGS+=("$arg")
done

# Execute the Java command
exec "$JAVACMD" "${JAVA_ARGS[@]}"