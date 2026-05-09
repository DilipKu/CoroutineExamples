# CoroutineExamples

A comprehensive Android project demonstrating various use cases and best practices for Kotlin Coroutines.

## Features

This project includes real-world examples of using Coroutines in Android development:

- **Network Calls (Retrofit)**:
    - Single Network Call
    - Series Network Calls (Sequential)
    - Parallel Network Calls
- **Database Operations (Room)**:
    - Performing CRUD operations using Coroutines.
- **Long Running Tasks**:
    - Executing background tasks without blocking the UI.
    - Running multiple tasks in parallel.
- **Error Handling**:
    - Using `try-catch` blocks.
    - Implementing `CoroutineExceptionHandler`.
    - Using `supervisorScope` to ignore errors in specific tasks and continue others.
- **Timeout**:
    - Adding execution time limits to tasks.
- **Unit Testing**:
    - Testing ViewModels that use Coroutines using `UnconfinedTestDispatcher` and `runTest`.

## Tech Stack

- **Language**: Kotlin
- **Asynchronous Programming**: Kotlin Coroutines
- **Networking**: Retrofit & Gson
- **Database**: Room
- **Image Loading**: Glide
- **UI**: ViewBinding, RecyclerView, ViewModel, LiveData
- **Testing**: JUnit, Mockito, kotlinx-coroutines-test

## Getting Started

1. Clone the repository.
2. Open the project in Android Studio.
3. Sync the Gradle files.
4. Run the app on an emulator or physical device.

## Examples Breakdown

- `MainActivity`: Entry point with links to all example activities.
- `BasicActivity`: Simple coroutine demonstrations (launch, async, scopes).
- `SingleNetworkCallActivity`: Fetching data from a single API endpoint.
- `SeriesNetworkCallsActivity`: Fetching data from multiple dependent API endpoints.
- `ParallelNetworkCallsActivity`: Fetching data from multiple independent API endpoints concurrently.
- `RoomDBActivity`: Local data persistence using Room and Coroutines.
- `TimeoutActivity`: Handling tasks that might take too long.
- `TryCatchActivity`: Standard error handling.
- `ExceptionHandlerActivity`: Global error handling within a scope.
- `IgnoreErrorAndContinueActivity`: Demonstrating the power of `SupervisorJob`.

## License

```
Copyright (C) 2026 CoroutineExamples

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```
