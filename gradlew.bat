@rem
@rem Copyright 2015 the original author or authors.
@rem
@rem Licensed under the Apache License, Version 2.0 (the "License");
@rem you may not use this file except in compliance with the License.
@rem You may obtain a copy of the License at
@rem
@rem      https://www.apache.org/licenses/LICENSE-2.0
@rem
@rem Unless required by applicable law or agreed to in writing, software
@rem distributed under the License is distributed on an "AS IS" BASIS,
@rem WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
@rem See the License for the specific language governing permissions and
@rem limitations under the License.
@rem
@echo off
setlocal
set DIRNAME=%~dp0
if "%DIRNAME%" == "" set DIRNAME=.
set APP_BASE_NAME=%~n0
set APP_HOME=%DIRNAME%
set DEFAULT_JVM_OPTS="-Xmx64m" "-Xms64m"
if "%JAVA_HOME%" == "" (
    set JAVACMD=java
) else (
    set JAVACMD="%JAVA_HOME%\bin\java"
)
if not exist %JAVACMD% (
    echo ERROR: JAVA_HOME is set to an invalid directory: %JAVA_HOME% >&2
    echo Please set the JAVA_HOME variable in your environment to match the >&2
    echo location of your Java installation. >&2
    exit /B 1
)
set CLASSPATH=%APP_HOME%\gradle\wrapper\gradle-wrapper.jar
set GRADLE_OPTS=
:collectArgs
if "%1" == "" goto endArgs
set GRADLE_OPTS=%GRADLE_OPTS% "%1"
shift
goto collectArgs
:endArgs
set JAVA_OPTS=%DEFAULT_JVM_OPTS%
%JAVACMD% %JAVA_OPTS% -classpath "%CLASSPATH%" org.gradle.wrapper.GradleWrapperMain %GRADLE_OPTS%
:end
endlocal
if %ERRORLEVEL% NEQ 0 exit /B %ERRORLEVEL%
