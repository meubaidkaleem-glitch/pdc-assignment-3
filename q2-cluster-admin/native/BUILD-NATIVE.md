# Building `nativempjdev.dll` in Visual Studio

Prerequisites: Visual Studio with the *Desktop development with C++* workload, a 64-bit JDK,
and MS-MPI (both the runtime and the SDK) installed.

## Step 1 - Empty DLL project

1. *File > New > Project > Empty Project (C++)*, name it `nativempjdev`.
2. Set the platform to **x64** (it must match the 64-bit JVM).
3. *Project > Properties > Configuration Properties > General > Configuration Type* =
   **Dynamic Library (.dll)**.

## Step 2 - Include directories

*C/C++ > General > Additional Include Directories*:

```
%JAVA_HOME%\include
%JAVA_HOME%\include\win32
C:\Program Files (x86)\Microsoft SDKs\MPI\Include
```

## Step 3 - Link MS-MPI

- *Linker > General > Additional Library Directories*:
  `C:\Program Files (x86)\Microsoft SDKs\MPI\Lib\x64`
- *Linker > Input > Additional Dependencies*: add `msmpi.lib`

## Step 4 - Add the native sources

From the MPJ Express source tree (the native device sources under `src/mpjdev/natmpjdev`) add all
`.c` files to *Source Files* and all `.h` JNI header files to *Header Files*
(*Add > Existing Item...*).

## Step 5 - Build and deploy

1. Build in **Release | x64**.
2. Copy `x64\Release\nativempjdev.dll` into `%MPJ_HOME%\lib`.
3. Test: `mpjrun.bat -np 2 -dev native RuntimeInfo` (MS-MPI's `mpiexec` must be on `PATH`).

If Java reports `UnsatisfiedLinkError`, the DLL is missing from `%MPJ_HOME%\lib`, was built as 32-bit,
or `msmpi.dll` is not on `PATH`.
