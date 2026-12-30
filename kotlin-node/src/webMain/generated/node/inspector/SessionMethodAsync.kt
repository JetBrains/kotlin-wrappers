// Automatically generated - do not modify!

package node.inspector

@js.union.JsUnion
sealed /* union */
external interface SessionMethod {
    sealed interface SCHEMA_GETDOMAINS : SessionMethod

    sealed interface RUNTIME_EVALUATE : SessionMethod

    sealed interface RUNTIME_AWAITPROMISE : SessionMethod

    sealed interface RUNTIME_CALLFUNCTIONON : SessionMethod

    sealed interface RUNTIME_GETPROPERTIES : SessionMethod

    sealed interface RUNTIME_RELEASEOBJECT : SessionMethod

    sealed interface RUNTIME_RELEASEOBJECTGROUP : SessionMethod

    sealed interface RUNTIME_RUNIFWAITINGFORDEBUGGER : SessionMethod

    sealed interface RUNTIME_ENABLE : SessionMethod

    sealed interface RUNTIME_DISABLE : SessionMethod

    sealed interface RUNTIME_DISCARDCONSOLEENTRIES : SessionMethod

    sealed interface RUNTIME_SETCUSTOMOBJECTFORMATTERENABLED : SessionMethod

    sealed interface RUNTIME_COMPILESCRIPT : SessionMethod

    sealed interface RUNTIME_RUNSCRIPT : SessionMethod

    sealed interface RUNTIME_QUERYOBJECTS : SessionMethod

    sealed interface RUNTIME_GLOBALLEXICALSCOPENAMES : SessionMethod

    sealed interface DEBUGGER_ENABLE : SessionMethod

    sealed interface DEBUGGER_DISABLE : SessionMethod

    sealed interface DEBUGGER_SETBREAKPOINTSACTIVE : SessionMethod

    sealed interface DEBUGGER_SETSKIPALLPAUSES : SessionMethod

    sealed interface DEBUGGER_SETBREAKPOINTBYURL : SessionMethod

    sealed interface DEBUGGER_SETBREAKPOINT : SessionMethod

    sealed interface DEBUGGER_REMOVEBREAKPOINT : SessionMethod

    sealed interface DEBUGGER_GETPOSSIBLEBREAKPOINTS : SessionMethod

    sealed interface DEBUGGER_CONTINUETOLOCATION : SessionMethod

    sealed interface DEBUGGER_PAUSEONASYNCCALL : SessionMethod

    sealed interface DEBUGGER_STEPOVER : SessionMethod

    sealed interface DEBUGGER_STEPINTO : SessionMethod

    sealed interface DEBUGGER_STEPOUT : SessionMethod

    sealed interface DEBUGGER_PAUSE : SessionMethod

    sealed interface DEBUGGER_SCHEDULESTEPINTOASYNC : SessionMethod

    sealed interface DEBUGGER_RESUME : SessionMethod

    sealed interface DEBUGGER_GETSTACKTRACE : SessionMethod

    sealed interface DEBUGGER_SEARCHINCONTENT : SessionMethod

    sealed interface DEBUGGER_SETSCRIPTSOURCE : SessionMethod

    sealed interface DEBUGGER_RESTARTFRAME : SessionMethod

    sealed interface DEBUGGER_GETSCRIPTSOURCE : SessionMethod

    sealed interface DEBUGGER_SETPAUSEONEXCEPTIONS : SessionMethod

    sealed interface DEBUGGER_EVALUATEONCALLFRAME : SessionMethod

    sealed interface DEBUGGER_SETVARIABLEVALUE : SessionMethod

    sealed interface DEBUGGER_SETRETURNVALUE : SessionMethod

    sealed interface DEBUGGER_SETASYNCCALLSTACKDEPTH : SessionMethod

    sealed interface DEBUGGER_SETBLACKBOXPATTERNS : SessionMethod

    sealed interface DEBUGGER_SETBLACKBOXEDRANGES : SessionMethod

    sealed interface CONSOLE_ENABLE : SessionMethod

    sealed interface CONSOLE_DISABLE : SessionMethod

    sealed interface CONSOLE_CLEARMESSAGES : SessionMethod

    sealed interface PROFILER_ENABLE : SessionMethod

    sealed interface PROFILER_DISABLE : SessionMethod

    sealed interface PROFILER_SETSAMPLINGINTERVAL : SessionMethod

    sealed interface PROFILER_START : SessionMethod

    sealed interface PROFILER_STOP : SessionMethod

    sealed interface PROFILER_STARTPRECISECOVERAGE : SessionMethod

    sealed interface PROFILER_STOPPRECISECOVERAGE : SessionMethod

    sealed interface PROFILER_TAKEPRECISECOVERAGE : SessionMethod

    sealed interface PROFILER_GETBESTEFFORTCOVERAGE : SessionMethod

    sealed interface HEAPPROFILER_ENABLE : SessionMethod

    sealed interface HEAPPROFILER_DISABLE : SessionMethod

    sealed interface HEAPPROFILER_STARTTRACKINGHEAPOBJECTS : SessionMethod

    sealed interface HEAPPROFILER_STOPTRACKINGHEAPOBJECTS : SessionMethod

    sealed interface HEAPPROFILER_TAKEHEAPSNAPSHOT : SessionMethod

    sealed interface HEAPPROFILER_COLLECTGARBAGE : SessionMethod

    sealed interface HEAPPROFILER_GETOBJECTBYHEAPOBJECTID : SessionMethod

    sealed interface HEAPPROFILER_ADDINSPECTEDHEAPOBJECT : SessionMethod

    sealed interface HEAPPROFILER_GETHEAPOBJECTID : SessionMethod

    sealed interface HEAPPROFILER_STARTSAMPLING : SessionMethod

    sealed interface HEAPPROFILER_STOPSAMPLING : SessionMethod

    sealed interface HEAPPROFILER_GETSAMPLINGPROFILE : SessionMethod

    sealed interface IO_READ : SessionMethod

    sealed interface IO_CLOSE : SessionMethod

    sealed interface NETWORK_DISABLE : SessionMethod

    sealed interface NETWORK_ENABLE : SessionMethod

    sealed interface NETWORK_GETREQUESTPOSTDATA : SessionMethod

    sealed interface NETWORK_GETRESPONSEBODY : SessionMethod

    sealed interface NETWORK_STREAMRESOURCECONTENT : SessionMethod

    sealed interface NETWORK_LOADNETWORKRESOURCE : SessionMethod

    sealed interface NODERUNTIME_ENABLE : SessionMethod

    sealed interface NODERUNTIME_DISABLE : SessionMethod

    sealed interface NODERUNTIME_NOTIFYWHENWAITINGFORDISCONNECT : SessionMethod

    sealed interface NODETRACING_GETCATEGORIES : SessionMethod

    sealed interface NODETRACING_START : SessionMethod

    sealed interface NODETRACING_STOP : SessionMethod

    sealed interface NODEWORKER_SENDMESSAGETOWORKER : SessionMethod

    sealed interface NODEWORKER_ENABLE : SessionMethod

    sealed interface NODEWORKER_DISABLE : SessionMethod

    sealed interface NODEWORKER_DETACH : SessionMethod

    sealed interface TARGET_SETAUTOATTACH : SessionMethod
}

inline val SessionMethod.Companion.SCHEMA_GETDOMAINS: SessionMethod.SCHEMA_GETDOMAINS
    get() = js.reflect.unsafeCast("Schema.getDomains")

inline val SessionMethod.Companion.RUNTIME_EVALUATE: SessionMethod.RUNTIME_EVALUATE
    get() = js.reflect.unsafeCast("Runtime.evaluate")

inline val SessionMethod.Companion.RUNTIME_AWAITPROMISE: SessionMethod.RUNTIME_AWAITPROMISE
    get() = js.reflect.unsafeCast("Runtime.awaitPromise")

inline val SessionMethod.Companion.RUNTIME_CALLFUNCTIONON: SessionMethod.RUNTIME_CALLFUNCTIONON
    get() = js.reflect.unsafeCast("Runtime.callFunctionOn")

inline val SessionMethod.Companion.RUNTIME_GETPROPERTIES: SessionMethod.RUNTIME_GETPROPERTIES
    get() = js.reflect.unsafeCast("Runtime.getProperties")

inline val SessionMethod.Companion.RUNTIME_RELEASEOBJECT: SessionMethod.RUNTIME_RELEASEOBJECT
    get() = js.reflect.unsafeCast("Runtime.releaseObject")

inline val SessionMethod.Companion.RUNTIME_RELEASEOBJECTGROUP: SessionMethod.RUNTIME_RELEASEOBJECTGROUP
    get() = js.reflect.unsafeCast("Runtime.releaseObjectGroup")

inline val SessionMethod.Companion.RUNTIME_RUNIFWAITINGFORDEBUGGER: SessionMethod.RUNTIME_RUNIFWAITINGFORDEBUGGER
    get() = js.reflect.unsafeCast("Runtime.runIfWaitingForDebugger")

inline val SessionMethod.Companion.RUNTIME_ENABLE: SessionMethod.RUNTIME_ENABLE
    get() = js.reflect.unsafeCast("Runtime.enable")

inline val SessionMethod.Companion.RUNTIME_DISABLE: SessionMethod.RUNTIME_DISABLE
    get() = js.reflect.unsafeCast("Runtime.disable")

inline val SessionMethod.Companion.RUNTIME_DISCARDCONSOLEENTRIES: SessionMethod.RUNTIME_DISCARDCONSOLEENTRIES
    get() = js.reflect.unsafeCast("Runtime.discardConsoleEntries")

inline val SessionMethod.Companion.RUNTIME_SETCUSTOMOBJECTFORMATTERENABLED: SessionMethod.RUNTIME_SETCUSTOMOBJECTFORMATTERENABLED
    get() = js.reflect.unsafeCast("Runtime.setCustomObjectFormatterEnabled")

inline val SessionMethod.Companion.RUNTIME_COMPILESCRIPT: SessionMethod.RUNTIME_COMPILESCRIPT
    get() = js.reflect.unsafeCast("Runtime.compileScript")

inline val SessionMethod.Companion.RUNTIME_RUNSCRIPT: SessionMethod.RUNTIME_RUNSCRIPT
    get() = js.reflect.unsafeCast("Runtime.runScript")

inline val SessionMethod.Companion.RUNTIME_QUERYOBJECTS: SessionMethod.RUNTIME_QUERYOBJECTS
    get() = js.reflect.unsafeCast("Runtime.queryObjects")

inline val SessionMethod.Companion.RUNTIME_GLOBALLEXICALSCOPENAMES: SessionMethod.RUNTIME_GLOBALLEXICALSCOPENAMES
    get() = js.reflect.unsafeCast("Runtime.globalLexicalScopeNames")

inline val SessionMethod.Companion.DEBUGGER_ENABLE: SessionMethod.DEBUGGER_ENABLE
    get() = js.reflect.unsafeCast("Debugger.enable")

inline val SessionMethod.Companion.DEBUGGER_DISABLE: SessionMethod.DEBUGGER_DISABLE
    get() = js.reflect.unsafeCast("Debugger.disable")

inline val SessionMethod.Companion.DEBUGGER_SETBREAKPOINTSACTIVE: SessionMethod.DEBUGGER_SETBREAKPOINTSACTIVE
    get() = js.reflect.unsafeCast("Debugger.setBreakpointsActive")

inline val SessionMethod.Companion.DEBUGGER_SETSKIPALLPAUSES: SessionMethod.DEBUGGER_SETSKIPALLPAUSES
    get() = js.reflect.unsafeCast("Debugger.setSkipAllPauses")

inline val SessionMethod.Companion.DEBUGGER_SETBREAKPOINTBYURL: SessionMethod.DEBUGGER_SETBREAKPOINTBYURL
    get() = js.reflect.unsafeCast("Debugger.setBreakpointByUrl")

inline val SessionMethod.Companion.DEBUGGER_SETBREAKPOINT: SessionMethod.DEBUGGER_SETBREAKPOINT
    get() = js.reflect.unsafeCast("Debugger.setBreakpoint")

inline val SessionMethod.Companion.DEBUGGER_REMOVEBREAKPOINT: SessionMethod.DEBUGGER_REMOVEBREAKPOINT
    get() = js.reflect.unsafeCast("Debugger.removeBreakpoint")

inline val SessionMethod.Companion.DEBUGGER_GETPOSSIBLEBREAKPOINTS: SessionMethod.DEBUGGER_GETPOSSIBLEBREAKPOINTS
    get() = js.reflect.unsafeCast("Debugger.getPossibleBreakpoints")

inline val SessionMethod.Companion.DEBUGGER_CONTINUETOLOCATION: SessionMethod.DEBUGGER_CONTINUETOLOCATION
    get() = js.reflect.unsafeCast("Debugger.continueToLocation")

inline val SessionMethod.Companion.DEBUGGER_PAUSEONASYNCCALL: SessionMethod.DEBUGGER_PAUSEONASYNCCALL
    get() = js.reflect.unsafeCast("Debugger.pauseOnAsyncCall")

inline val SessionMethod.Companion.DEBUGGER_STEPOVER: SessionMethod.DEBUGGER_STEPOVER
    get() = js.reflect.unsafeCast("Debugger.stepOver")

inline val SessionMethod.Companion.DEBUGGER_STEPINTO: SessionMethod.DEBUGGER_STEPINTO
    get() = js.reflect.unsafeCast("Debugger.stepInto")

inline val SessionMethod.Companion.DEBUGGER_STEPOUT: SessionMethod.DEBUGGER_STEPOUT
    get() = js.reflect.unsafeCast("Debugger.stepOut")

inline val SessionMethod.Companion.DEBUGGER_PAUSE: SessionMethod.DEBUGGER_PAUSE
    get() = js.reflect.unsafeCast("Debugger.pause")

inline val SessionMethod.Companion.DEBUGGER_SCHEDULESTEPINTOASYNC: SessionMethod.DEBUGGER_SCHEDULESTEPINTOASYNC
    get() = js.reflect.unsafeCast("Debugger.scheduleStepIntoAsync")

inline val SessionMethod.Companion.DEBUGGER_RESUME: SessionMethod.DEBUGGER_RESUME
    get() = js.reflect.unsafeCast("Debugger.resume")

inline val SessionMethod.Companion.DEBUGGER_GETSTACKTRACE: SessionMethod.DEBUGGER_GETSTACKTRACE
    get() = js.reflect.unsafeCast("Debugger.getStackTrace")

inline val SessionMethod.Companion.DEBUGGER_SEARCHINCONTENT: SessionMethod.DEBUGGER_SEARCHINCONTENT
    get() = js.reflect.unsafeCast("Debugger.searchInContent")

inline val SessionMethod.Companion.DEBUGGER_SETSCRIPTSOURCE: SessionMethod.DEBUGGER_SETSCRIPTSOURCE
    get() = js.reflect.unsafeCast("Debugger.setScriptSource")

inline val SessionMethod.Companion.DEBUGGER_RESTARTFRAME: SessionMethod.DEBUGGER_RESTARTFRAME
    get() = js.reflect.unsafeCast("Debugger.restartFrame")

inline val SessionMethod.Companion.DEBUGGER_GETSCRIPTSOURCE: SessionMethod.DEBUGGER_GETSCRIPTSOURCE
    get() = js.reflect.unsafeCast("Debugger.getScriptSource")

inline val SessionMethod.Companion.DEBUGGER_SETPAUSEONEXCEPTIONS: SessionMethod.DEBUGGER_SETPAUSEONEXCEPTIONS
    get() = js.reflect.unsafeCast("Debugger.setPauseOnExceptions")

inline val SessionMethod.Companion.DEBUGGER_EVALUATEONCALLFRAME: SessionMethod.DEBUGGER_EVALUATEONCALLFRAME
    get() = js.reflect.unsafeCast("Debugger.evaluateOnCallFrame")

inline val SessionMethod.Companion.DEBUGGER_SETVARIABLEVALUE: SessionMethod.DEBUGGER_SETVARIABLEVALUE
    get() = js.reflect.unsafeCast("Debugger.setVariableValue")

inline val SessionMethod.Companion.DEBUGGER_SETRETURNVALUE: SessionMethod.DEBUGGER_SETRETURNVALUE
    get() = js.reflect.unsafeCast("Debugger.setReturnValue")

inline val SessionMethod.Companion.DEBUGGER_SETASYNCCALLSTACKDEPTH: SessionMethod.DEBUGGER_SETASYNCCALLSTACKDEPTH
    get() = js.reflect.unsafeCast("Debugger.setAsyncCallStackDepth")

inline val SessionMethod.Companion.DEBUGGER_SETBLACKBOXPATTERNS: SessionMethod.DEBUGGER_SETBLACKBOXPATTERNS
    get() = js.reflect.unsafeCast("Debugger.setBlackboxPatterns")

inline val SessionMethod.Companion.DEBUGGER_SETBLACKBOXEDRANGES: SessionMethod.DEBUGGER_SETBLACKBOXEDRANGES
    get() = js.reflect.unsafeCast("Debugger.setBlackboxedRanges")

inline val SessionMethod.Companion.CONSOLE_ENABLE: SessionMethod.CONSOLE_ENABLE
    get() = js.reflect.unsafeCast("Console.enable")

inline val SessionMethod.Companion.CONSOLE_DISABLE: SessionMethod.CONSOLE_DISABLE
    get() = js.reflect.unsafeCast("Console.disable")

inline val SessionMethod.Companion.CONSOLE_CLEARMESSAGES: SessionMethod.CONSOLE_CLEARMESSAGES
    get() = js.reflect.unsafeCast("Console.clearMessages")

inline val SessionMethod.Companion.PROFILER_ENABLE: SessionMethod.PROFILER_ENABLE
    get() = js.reflect.unsafeCast("Profiler.enable")

inline val SessionMethod.Companion.PROFILER_DISABLE: SessionMethod.PROFILER_DISABLE
    get() = js.reflect.unsafeCast("Profiler.disable")

inline val SessionMethod.Companion.PROFILER_SETSAMPLINGINTERVAL: SessionMethod.PROFILER_SETSAMPLINGINTERVAL
    get() = js.reflect.unsafeCast("Profiler.setSamplingInterval")

inline val SessionMethod.Companion.PROFILER_START: SessionMethod.PROFILER_START
    get() = js.reflect.unsafeCast("Profiler.start")

inline val SessionMethod.Companion.PROFILER_STOP: SessionMethod.PROFILER_STOP
    get() = js.reflect.unsafeCast("Profiler.stop")

inline val SessionMethod.Companion.PROFILER_STARTPRECISECOVERAGE: SessionMethod.PROFILER_STARTPRECISECOVERAGE
    get() = js.reflect.unsafeCast("Profiler.startPreciseCoverage")

inline val SessionMethod.Companion.PROFILER_STOPPRECISECOVERAGE: SessionMethod.PROFILER_STOPPRECISECOVERAGE
    get() = js.reflect.unsafeCast("Profiler.stopPreciseCoverage")

inline val SessionMethod.Companion.PROFILER_TAKEPRECISECOVERAGE: SessionMethod.PROFILER_TAKEPRECISECOVERAGE
    get() = js.reflect.unsafeCast("Profiler.takePreciseCoverage")

inline val SessionMethod.Companion.PROFILER_GETBESTEFFORTCOVERAGE: SessionMethod.PROFILER_GETBESTEFFORTCOVERAGE
    get() = js.reflect.unsafeCast("Profiler.getBestEffortCoverage")

inline val SessionMethod.Companion.HEAPPROFILER_ENABLE: SessionMethod.HEAPPROFILER_ENABLE
    get() = js.reflect.unsafeCast("HeapProfiler.enable")

inline val SessionMethod.Companion.HEAPPROFILER_DISABLE: SessionMethod.HEAPPROFILER_DISABLE
    get() = js.reflect.unsafeCast("HeapProfiler.disable")

inline val SessionMethod.Companion.HEAPPROFILER_STARTTRACKINGHEAPOBJECTS: SessionMethod.HEAPPROFILER_STARTTRACKINGHEAPOBJECTS
    get() = js.reflect.unsafeCast("HeapProfiler.startTrackingHeapObjects")

inline val SessionMethod.Companion.HEAPPROFILER_STOPTRACKINGHEAPOBJECTS: SessionMethod.HEAPPROFILER_STOPTRACKINGHEAPOBJECTS
    get() = js.reflect.unsafeCast("HeapProfiler.stopTrackingHeapObjects")

inline val SessionMethod.Companion.HEAPPROFILER_TAKEHEAPSNAPSHOT: SessionMethod.HEAPPROFILER_TAKEHEAPSNAPSHOT
    get() = js.reflect.unsafeCast("HeapProfiler.takeHeapSnapshot")

inline val SessionMethod.Companion.HEAPPROFILER_COLLECTGARBAGE: SessionMethod.HEAPPROFILER_COLLECTGARBAGE
    get() = js.reflect.unsafeCast("HeapProfiler.collectGarbage")

inline val SessionMethod.Companion.HEAPPROFILER_GETOBJECTBYHEAPOBJECTID: SessionMethod.HEAPPROFILER_GETOBJECTBYHEAPOBJECTID
    get() = js.reflect.unsafeCast("HeapProfiler.getObjectByHeapObjectId")

inline val SessionMethod.Companion.HEAPPROFILER_ADDINSPECTEDHEAPOBJECT: SessionMethod.HEAPPROFILER_ADDINSPECTEDHEAPOBJECT
    get() = js.reflect.unsafeCast("HeapProfiler.addInspectedHeapObject")

inline val SessionMethod.Companion.HEAPPROFILER_GETHEAPOBJECTID: SessionMethod.HEAPPROFILER_GETHEAPOBJECTID
    get() = js.reflect.unsafeCast("HeapProfiler.getHeapObjectId")

inline val SessionMethod.Companion.HEAPPROFILER_STARTSAMPLING: SessionMethod.HEAPPROFILER_STARTSAMPLING
    get() = js.reflect.unsafeCast("HeapProfiler.startSampling")

inline val SessionMethod.Companion.HEAPPROFILER_STOPSAMPLING: SessionMethod.HEAPPROFILER_STOPSAMPLING
    get() = js.reflect.unsafeCast("HeapProfiler.stopSampling")

inline val SessionMethod.Companion.HEAPPROFILER_GETSAMPLINGPROFILE: SessionMethod.HEAPPROFILER_GETSAMPLINGPROFILE
    get() = js.reflect.unsafeCast("HeapProfiler.getSamplingProfile")

inline val SessionMethod.Companion.IO_READ: SessionMethod.IO_READ
    get() = js.reflect.unsafeCast("IO.read")

inline val SessionMethod.Companion.IO_CLOSE: SessionMethod.IO_CLOSE
    get() = js.reflect.unsafeCast("IO.close")

inline val SessionMethod.Companion.NETWORK_DISABLE: SessionMethod.NETWORK_DISABLE
    get() = js.reflect.unsafeCast("Network.disable")

inline val SessionMethod.Companion.NETWORK_ENABLE: SessionMethod.NETWORK_ENABLE
    get() = js.reflect.unsafeCast("Network.enable")

inline val SessionMethod.Companion.NETWORK_GETREQUESTPOSTDATA: SessionMethod.NETWORK_GETREQUESTPOSTDATA
    get() = js.reflect.unsafeCast("Network.getRequestPostData")

inline val SessionMethod.Companion.NETWORK_GETRESPONSEBODY: SessionMethod.NETWORK_GETRESPONSEBODY
    get() = js.reflect.unsafeCast("Network.getResponseBody")

inline val SessionMethod.Companion.NETWORK_STREAMRESOURCECONTENT: SessionMethod.NETWORK_STREAMRESOURCECONTENT
    get() = js.reflect.unsafeCast("Network.streamResourceContent")

inline val SessionMethod.Companion.NETWORK_LOADNETWORKRESOURCE: SessionMethod.NETWORK_LOADNETWORKRESOURCE
    get() = js.reflect.unsafeCast("Network.loadNetworkResource")

inline val SessionMethod.Companion.NODERUNTIME_ENABLE: SessionMethod.NODERUNTIME_ENABLE
    get() = js.reflect.unsafeCast("NodeRuntime.enable")

inline val SessionMethod.Companion.NODERUNTIME_DISABLE: SessionMethod.NODERUNTIME_DISABLE
    get() = js.reflect.unsafeCast("NodeRuntime.disable")

inline val SessionMethod.Companion.NODERUNTIME_NOTIFYWHENWAITINGFORDISCONNECT: SessionMethod.NODERUNTIME_NOTIFYWHENWAITINGFORDISCONNECT
    get() = js.reflect.unsafeCast("NodeRuntime.notifyWhenWaitingForDisconnect")

inline val SessionMethod.Companion.NODETRACING_GETCATEGORIES: SessionMethod.NODETRACING_GETCATEGORIES
    get() = js.reflect.unsafeCast("NodeTracing.getCategories")

inline val SessionMethod.Companion.NODETRACING_START: SessionMethod.NODETRACING_START
    get() = js.reflect.unsafeCast("NodeTracing.start")

inline val SessionMethod.Companion.NODETRACING_STOP: SessionMethod.NODETRACING_STOP
    get() = js.reflect.unsafeCast("NodeTracing.stop")

inline val SessionMethod.Companion.NODEWORKER_SENDMESSAGETOWORKER: SessionMethod.NODEWORKER_SENDMESSAGETOWORKER
    get() = js.reflect.unsafeCast("NodeWorker.sendMessageToWorker")

inline val SessionMethod.Companion.NODEWORKER_ENABLE: SessionMethod.NODEWORKER_ENABLE
    get() = js.reflect.unsafeCast("NodeWorker.enable")

inline val SessionMethod.Companion.NODEWORKER_DISABLE: SessionMethod.NODEWORKER_DISABLE
    get() = js.reflect.unsafeCast("NodeWorker.disable")

inline val SessionMethod.Companion.NODEWORKER_DETACH: SessionMethod.NODEWORKER_DETACH
    get() = js.reflect.unsafeCast("NodeWorker.detach")

inline val SessionMethod.Companion.TARGET_SETAUTOATTACH: SessionMethod.TARGET_SETAUTOATTACH
    get() = js.reflect.unsafeCast("Target.setAutoAttach")
