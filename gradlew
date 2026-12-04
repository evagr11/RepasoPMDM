#!/bin/sh
# Gradle start up script (versión reducida)
APP_HOME=$( cd -P "$( dirname "$0" )" > /dev/null && pwd -P ) || exit
if [ -n "$JAVA_HOME" ]; then JAVACMD=$JAVA_HOME/bin/java; else JAVACMD=java; fi
exec "$JAVACMD" -Xmx64m -Xms64m $JAVA_OPTS $GRADLE_OPTS "-Dorg.gradle.appname=gradlew" -jar "$APP_HOME/gradle/wrapper/gradle-wrapper.jar" "$@"
