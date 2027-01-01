package karakum.browser

private const val SVG_ANIMATED_ENUMERATION_BEFORE = "\ninterface SVGAnimatedEnumeration {"
private const val SVG_ANIMATED_ENUMERATION_AFTER = "\ninterface SVGAnimatedEnumeration<T> {"

internal fun String.applyPatches(): String {
    return patchVideoFrameCallback()
        .removeDuplicatedInstanceConstants()
        .applyReadyStatePatches()
        .applyEnumPatches()
        .patchMimeTypes()
        // TODO: report nullability problem
        .replace("  toJSON(): any;", "  toJSON(): object;")
        .replace(" extends NodeListOf<", " extends NodeList<")
        .replace(": NodeListOf<", ": NodeList<")
        .replace(" extends HTMLCollectionOf<", " extends HTMLCollection<")
        .replace(": HTMLCollectionOf<", ": HTMLCollection<")
        .patchQuerySelectors()
        .patchInterface("Element") {
            it.replace(
                """
            matches<K extends keyof HTMLElementTagNameMap>(selectors: K): this is HTMLElementTagNameMap[K];
            matches<K extends keyof SVGElementTagNameMap>(selectors: K): this is SVGElementTagNameMap[K];
            matches<K extends keyof MathMLElementTagNameMap>(selectors: K): this is MathMLElementTagNameMap[K];
            """.trimIndent().prependIndent("    ") + "\n",
                "",
            )
        }
        .replace(Regex("""(\n\s+)get (.+)\(\)(: string;)\n\s+set .+\(.+: string \| null\);"""), "$1$2$3")
        .replace(Regex("""(\n\s+)get (.+)\(\)(: .+;)"""), "$1readonly $2$3")
        .replace(Regex("""\n\s+set .+\(.+: string\);"""), "")
        .replace("    autocapitalize: string;", "    autocapitalize: $AUTO_CAPITALIZE;")
        .replace("""    fetchPriority: "high" | "low" | "auto";""", "    fetchPriority: $FETCH_PRIORITY;")
        .replace("""    hidden: boolean | "until-found";""", "    hidden: $HIDDEN;")
        .replace(Regex("""(\ninterface \w+Error) \{"""), "$1 extends JsErrorLike {")
        .patchInterfaces("Request", "RequestInit", "XMLHttpRequest") {
            it.replace(Regex("""([( ]method\??: )string([;,])"""), "$1$REQUEST_METHOD$2")
        }
        // TODO: report
        .patchInterfaces("PublicKeyCredential", "AuthenticationResponseJSON", "RegistrationResponseJSON") {
            it.replace("authenticatorAttachment: string", "authenticatorAttachment: AuthenticatorAttachment")
                .replace("authenticatorAttachment?: string", "authenticatorAttachment?: AuthenticatorAttachment")
        }
        // TODO: report
        .patchInterface("PublicKeyCredentialRequestOptionsJSON") {
            it.replace("userVerification?: string;", "userVerification?: UserVerificationRequirement;")
        }
        .patchInterface("InputEvent") {
            it.replace("readonly inputType: string;", "readonly inputType: InputType;")
        }
        .patchInterface("InputEventInit") {
            it.replace("inputType?: string;", "inputType?: InputType;")
        }
        // TODO: report
        .patchInterface("PerformanceResourceTiming") {
            it.replace("readonly initiatorType: string;", "readonly initiatorType: $INITIATOR_TYPE;")
        }
        .patchInterface("Selection") {
            it.replace("readonly type: string;", "readonly type: $SELECTION_TYPE;")
        }
        .patchInterface("HTMLElement") {
            it.replace("    popover: string | null;", "    popover: $POPOVER | null;")
        }
        // TODO: report
        .patchInterface("HTMLTemplateElement") {
            it.replace("    shadowRootMode: string;", "    shadowRootMode: ShadowRootMode;")
                .replace("    shadowRootSlotAssignment: string;", "    shadowRootSlotAssignment: SlotAssignmentMode;")
        }
        // TODO: report
        .patchInterface("HTMLTrackElement") {
            it.replace("    kind: string;", "    kind: TextTrackKind;")
        }
        .patchInterface("HTMLOListElement") {
            it.replace("    type: string;", "    type: OListType;")
        }
        .patchInterface("DataTransferItem") {
            it.replace("kind: string;", "kind: DataTransferItemKind;")
        }
        .patchInterface("PopoverTargetAttributes") {
            it.replace(
                "    popoverTargetAction: string;",
                "    popoverTargetAction: $POPOVER_TARGET_ACTION;",
            )
        }
        .patchInterfaces("ToggleEvent", "ToggleEventInit") {
            it.replace("State: string;", "State: $TOGGLE_STATE;")
                .replace("State?: string;", "State?: $TOGGLE_STATE;")
        }
        .patchInterface("HTMLFormElement") {
            it.replace("    method: string;", "    method: $FORM_METHOD;")
                .replace("    enctype: string;", "    enctype: $FORM_ENCTYPE;")
        }
        .replace("    formMethod: string;", "    formMethod: $FORM_METHOD;")
        .replace("    formEnctype: string;", "    formEnctype: $FORM_ENCTYPE;")
        .patchInterface("ProgressEvent") {
            it.replace("\n    readonly target: T | null;", "")
        }
        .replace("ProgressEvent<T extends EventTarget = EventTarget>", "ProgressEvent")
        .replace("ProgressEvent<FileReader>", "ProgressEvent")
        .patchInterface("CustomEvent") {
            it.replace("\n    readonly detail: T;", "\n    readonly detail: D;")
        }
        .replace(" CustomEvent<T = any>", " CustomEvent<D = any>")
        .patchInterface("CustomEventInit") {
            it.replace("\n    detail?: T;", "\n    detail?: D;")
        }
        .replace(" CustomEventInit<T = any>", " CustomEventInit<D = any>")
        .replace(" CustomEventInit<T>", " CustomEventInit<D>")
        .patchInterface("MessageEvent") {
            it.replace("\n    readonly data: T;", "\n    readonly data: D;")
        }
        .replace(" MessageEvent<T = any>", " MessageEvent<D = any>")
        .patchInterface("MessageEventInit") {
            it.replace("\n    data?: T;", "\n    data?: D;")
        }
        .replace(" MessageEventInit<T = any>", " MessageEventInit<D = any>")
        .replace(" MessageEventInit<T>", " MessageEventInit<D>")
        .patchInterface("URLSearchParams") {
            it.replace("name: string", "key: string")
                .replace(
                    "    has(key: string, value?: string): boolean;",
                    "    has(key: string): boolean;" +
                            "\n    has(key: string, value: string): boolean;",
                )
        }
        .patchInterface("MediaKeyStatusMap") {
            it.replace("(keyId: ", "(key: ")
        }
        .patchInterface("StylePropertyMapReadOnly") {
            it.replace("has(property: ", "has(key: ")
        }
        .patchInterface("EventModifierInit") {
            it.replace("    ", "    readonly ")
        }
        // FormData
        .replace(
            "\n    append(name: string, value: string | Blob): void;\n" +
                    "    append(name: string, value: string): void;\n",
            "\n    append(name: string, value: string | Blob): void;\n",
        )
        .replace(
            "\n    set(name: string, value: string | Blob): void;\n" +
                    "    set(name: string, value: string): void;\n",
            "\n    set(name: string, value: string | Blob): void;\n",
        )
        .replace("    getReader(options: { mode: \"byob\" }): ReadableStreamBYOBReader;\n", "")
        .replace(
            ", strategy?: { highWaterMark?: number }): ReadableStream<",
            ", strategy?: QueuingStrategy<R>): ReadableStream<",
        )
        .patchInterface("ReadableStream") {
            "$it\n    values(options?: ReadableStreamIteratorOptions): AsyncIterator<R>"
        }
        // TRUSTED TYPES START
        .replace(
            "parseFromString(string: string,",
            "parseFromString(string: TrustedHTML | string,",
        )
        .replace(
            "innerHTML: string;",
            "innerHTML: TrustedHTML | string;",
        )
        .replace(
            "outerHTML: string;",
            "outerHTML: TrustedHTML | string;",
        )
        .replace(
            "srcdoc: string;",
            "srcdoc: TrustedHTML | string;",
        )
        .replace(
            "parseHTMLUnsafe(html: string, ",
            "parseHTMLUnsafe(html: TrustedHTML | string, ",
        )
        .replace(
            "setHTMLUnsafe(html: string, ",
            "setHTMLUnsafe(html: TrustedHTML | string, ",
        )
        .replace(
            "insertAdjacentHTML(position: InsertPosition, string: string): void;",
            "insertAdjacentHTML(position: InsertPosition, string: TrustedHTML | string): void;",
        )
        .replace(
            "createContextualFragment(string: string)",
            "createContextualFragment(string: TrustedHTML | string)",
        )
        .replace(
            "register(scriptURL: string | URL,",
            "register(scriptURL: TrustedScriptURL | string | URL,",
        )
        .patchVars("SharedWorker", "Worker") {
            it.replace(
                "new(scriptURL: string | URL,",
                "new(scriptURL: TrustedScriptURL | string | URL,",
            )
        }
        .splitUnion("TrustedHTML | string")
        .splitUnion("TrustedScriptURL | string | URL")
        .splitUnion("(TrustedHTML | string)[]", "TrustedHTML[] | string[]")
        // TRUSTED TYPES END
        .replace(""""$Ed25519" | { name: "$Ed25519" }""", "${Ed25519}Algorithm")
        .replace(""""$X25519" | { name: "$X25519" }""", "${X25519}Algorithm")
        .replace("    reason?: any;", "    reason?: JsError | undefined;")
        .replace("readonly reason: any;", "readonly reason: JsErrorLike | undefined;")
        .replace("(reason?: any)", "(reason?: JsError | undefined)")
        .replace("\n    exportKey(format: KeyFormat, key: CryptoKey): Promise<ArrayBuffer | JsonWebKey>;", "")
        .splitUnion("string | string[]")
        .splitUnion("string | number[]")
        .splitUnion("string | BufferSource")
        .splitUnion("number[] | Float32Array")
        .splitUnion("string | WorkerOptions")
        .splitUnion("string | ElementCreationOptions")
        .splitUnion("TogglePopoverOptions | boolean")
        .splitUnion("(Element | Text)[]", "Element[] | Text[]")
        .splitUnion("(Node | string)[]", "Node[] | string[]")
        .patchInterface("ParentNode") {
            it.replace(
                "\n    replaceChildren(...nodes: string[]): void;",
                "\n    replaceChildren(...nodes: string[]): void;" +
                        "\n    replaceChildren(): void;",
            )
        }
        .splitUnion("(CSSStyleValue | string)[]", "CSSStyleValue[] | string[]")
        .splitUnion("boolean | ImportNodeOptions")
        .replace(
            "importNode<T extends Node>(node: T, options?: boolean)",
            "importNode<T extends Node>(node: T, subtree?: boolean)",
        )
        .splitUnion("HTMLOptionElement | HTMLOptGroupElement")
        .splitUnion("ViewTransitionUpdateCallback | StartViewTransitionOptions")
        .splitUnion("HTMLElement | number")
        .splitUnion("string[][] | Record<string, string> | string | URLSearchParams")
        .splitTypealias("BinaryData")
        .splitUnion("string | ArrayBuffer | ArrayBufferView")
        .splitUnion("Document | XMLHttpRequestBodyInit")
        .splitTypealias("XMLHttpRequestBodyInit")
        .splitUnion("Blob | BufferSource | FormData | URLSearchParams | string")
        .extractUrlLike()
        .splitUnion("string | URLLike")
        .splitUnion("string | URL")
        .splitUnion("string | Blob")
        .replace("(request: RequestInfo | URL,", "(url: string | URL | Request,")
        .replace("(request?: RequestInfo | URL,", "(url?: string | URL | Request,")
        .replace("(request: RequestInfo | URL)", "(url: string | URL | Request)")
        .replace("(request?: RequestInfo | URL)", "(url?: string | URL | Request)")
        .replace("(input: RequestInfo | URL,", "(url: string | URLLike | Request,")
        .splitUnion("string | URL | Request")
        .splitUnion("string | URLLike | Request")
        .replace("(url: Request,", "(request: Request,")
        .replace("(url?: Request,", "(request?: Request,")
        .replace("(url: Request)", "(request: Request)")
        .replace("(url?: Request)", "(request?: Request)")
        .splitUnion("RequestInfo | URL", "RequestInfo | URLLike")
        .splitUnion("RequestInfo", "Request | string")
        .splitUnion("URLPatternInput", "string | URLPatternInit")
        .replace("(requests: string[])", "(urls: string[])")
        .patchVar("WebSocket") {
            it.replace(", protocols?: string)", ", protocol?: string)")
        }
        .splitTypealias("HeadersInit", safeMode = true)
        .patchVar("Headers") {
            it.replaceFirst("new(init: Headers)", "new(init: HeadersInit)")
        }
        .splitUnion("[string, string][] | Record<string, string> | Headers")
        .splitUnion("MediaStreamTrack | string")
        .splitUnion("Path2D | string")
        .splitUnion("string | PerformanceMeasureOptions")
        .splitUnion("BufferSource | Blob | string")
        .splitUnion("AlgorithmIdentifier | AesDerivedKeyParams | HmacImportParams | HkdfParams | Pbkdf2Params")
        .splitUnion("AlgorithmIdentifier | EcdhKeyDeriveParams | HkdfParams | Pbkdf2Params")
        .splitUnion("AlgorithmIdentifier | RsaHashedImportParams | EcKeyImportParams | HmacImportParams | AesKeyAlgorithm")
        .splitUnion("AlgorithmIdentifier | RsaOaepParams | AesCtrParams | AesCbcParams | AesGcmParams")
        .splitUnion("AlgorithmIdentifier | RsaPssParams | EcdsaParams")
        .splitTypealias("AlgorithmIdentifier", safeMode = true)
        .splitUnion("RsaHashedKeyGenParams | EcKeyGenParams")
        .splitUnion("AesKeyGenParams | HmacKeyGenParams | Pbkdf2Params")
        .splitUnion("IDBValidKey | IDBKeyRange")
        .splitUnion("PaymentDetailsUpdate | PromiseLike<PaymentDetailsUpdate>")
        .splitUnion("Response | PromiseLike<Response>")
        .splitUnion("Keyframe[] | PropertyIndexedKeyframes")
        .splitUnion("number | KeyframeAnimationOptions")
        .splitUnion("number | KeyframeEffectOptions")
        .patchDomGeometry()
        .patchDecodeAudioData()
        .replace(GET_CONTEXT_WITH_OPTIONS_REGEX, "")
        .replace(GET_CONTEXT_REGEX, "")
        .replace("quality?: any", "quality?: number")
        .replace("clearWatch(watchId: number)", "clearWatch(watchId: $GEOLOCATION_WATCH_ID)")
        .replace(": PositionOptions): number;", ": PositionOptions): $GEOLOCATION_WATCH_ID;")
        .replaceFirst("readonly labels: NodeList;", "readonly labels: NodeList<HTMLLabelElement>;")
        .replaceFirst(
            """    setFormValue(value: File | string | FormData | null, state?: File | string | FormData | null): void;""",
            sequenceOf(
                """    setFormValue(value: File | null, state?: File | null): void;""",
                """    setFormValue(value: string | null, state?: string | null): void;""",
                """    setFormValue(value: FormData | null, state?: FormData | null): void;""",
            ).joinToString("\n"),
        )
        .patchVar("CSSRotate") {
            val lines = listOf(
                """new(angle: CSSNumericValue): CSSRotate;""",
                """new(x: CSSNumberish, y: CSSNumberish, z: CSSNumberish, angle: CSSNumericValue): CSSRotate;""",
            )

            it.replaceFirst(
                lines.joinToString("\n    "),
                lines.reversed().joinToString("\n    "),
            )
        }
        // TODO: use `Error`
        .replace("  error(e?: any)", "  error(error?: JsError)")
        .replace(
            Regex("""forEach\(callbackfn: \(value: ([\w\[\]]+), .+?, thisArg\?: any\): void;"""),
            "forEach(action: (item: $1) => void): void;",
        )
        .replace("): undefined | CSSStyleValue", "): CSSStyleValue | undefined")
        .replace(
            "FileSystemWritableFileStream extends WritableStream {",
            "FileSystemWritableFileStream extends WritableStream<FileSystemWriteChunkType> {",
        )
        .patchCollections()
        .replace(
            "arg?: boolean | ScrollIntoViewOptions",
            "options?: ScrollIntoViewOptions",
        )
        .replace(""": "jwk"""", ": KeyFormat.jwk")
        .replace(""": Exclude<KeyFormat, "jwk">""", ": KeyFormat")
        .replace(
            "getModifierState(keyArg: string): boolean",
            "getModifierState(keyArg: $MODIFIER_KEY_CODE): boolean",
        )
        // TODO: apply for `KeyboardEvent` only
        .replace(
            "readonly code: string",
            "readonly code: KeyCode",
        )
        .replace(
            "code?: string",
            "code?: KeyCode",
        )
        .replace(
            "referrerPolicy: string",
            "referrerPolicy: ReferrerPolicy",
        )
        .replace(
            """decoding: "async" | "sync" | "auto";""",
            """decoding: ImageDecoding;""",
        )
        .replace(
            """loading: "eager" | "lazy";""",
            """loading: Loading;""",
        )
        .replace(
            """enterKeyHint: string;""",
            """enterKeyHint: EnterKeyHint;""",
        )
        .replace(
            """inputMode: string;""",
            """inputMode: InputMode;""",
        )
        .replace(
            "crossOrigin: string",
            "crossOrigin: CrossOrigin",
        )
        .replace(
            "closedBy: string",
            "closedBy: ClosedBy",
        )
        .patchInterfaces("PointerEvent", "PointerEventInit") {
            it.replace("pointerType: string;", "pointerType: PointerType;")
                .replace("pointerType?: string;", "pointerType?: PointerType;")
        }
        .patchInterface("DOMTokenList") {
            it.replace(": string", ": T")
        }
        .replace("interface DOMTokenList {", "interface DOMTokenList<T : JsAny> {")
        .replace("classList: DOMTokenList;", "classList: DOMTokenList<ClassName>;")
        .replace("blocking: DOMTokenList;", "blocking: DOMTokenList<$BLOCKING>;")
        .replace("htmlFor: DOMTokenList;", "htmlFor: DOMTokenList<ElementId>;")
        .replace(": DOMTokenList;", ": DOMTokenList<String>;")
        .replace("className: string", "className: ClassName")
        .replace("classNames: string", "classNames: ClassName")
        .replace("elementId: string", "elementId: ElementId")
        .patchInterface("Element") {
            it.replace("id: string;", "id: ElementId;")
        }
        .patchInterface("HTMLLabelElement") {
            it.replace("htmlFor: string;", "htmlFor: ElementId;")
        }
        .patchInterface("SVGAnimatedEnumeration") {
            it.replace("Val: number;", "Val: T;")
        }
        // TODO: report bug
        .replace(
            "internalformat: GLint,",
            "internalformat: GLenum,",
        )
        .replace(
            """    texParameterf(target: GLenum, pname: GLenum, param: GLfloat): void;""",
            sequenceOf(
                """    texParameterf(target: GLenum, pname: GLenum, param: GLenum): void;""",
                """    texParameterf(target: GLenum, pname: GLenum, param: GLfloat): void;""",
            ).joinToString("\n"),
        )
        .replace(
            """    texParameteri(target: GLenum, pname: GLenum, param: GLint): void;""",
            sequenceOf(
                """    texParameteri(target: GLenum, pname: GLenum, param: GLenum): void;""",
                """    texParameteri(target: GLenum, pname: GLenum, param: GLint): void;""",
            ).joinToString("\n"),
        )
        .replace(" MessageEventTarget<MessagePort>", " MessageEventTarget")
        .replace(" MessageEventTarget<Worker>", " MessageEventTarget")
        .replace(" MessageEventTarget<T>", " MessageEventTarget")
        .replace(SVG_ANIMATED_ENUMERATION_BEFORE, SVG_ANIMATED_ENUMERATION_AFTER)
        .applyInlineUnionPatches()
        .patchInterface("Console") {
            it.splitToSequence("\n")
                .flatMap { line ->
                    val additionalLine = line.replace(
                        "(...data: any[])",
                        "(...data: (string | undefined)[])",
                    )

                    sequenceOf(line, additionalLine)
                        .distinct()
                }
                .joinToString("\n")
        }
        .addStrictPostMessageSupport()
        .patchVar("AudioWorkletNode") {
            it.replace(
                "new(context: BaseAudioContext, name: string, options?: AudioWorkletNodeOptions): AudioWorkletNode;",
                "new(context: BaseAudioContext, name: AudioWorkletProcessorName, options?: AudioWorkletNodeOptions): AudioWorkletNode;",
            )
        }
        .patchInterface("Document") {
            it.replace(
                "(unused1?: string, unused2?: string): ",
                "(): ",
            )
        }
        .patchInterfaces(
            "HTMLButtonElement",
            "CommandEvent",
            "CommandEventInit",
        ) {
            it.replace("command: string", "command: Command")
                .replace("command?: string", "command?: Command")
        }
        .patchInterface("Node") {
            it.replace(
                "compareDocumentPosition(other: Node): number;",
                "compareDocumentPosition(other: Node): $NODE_POSITION;",
            )
        }
        .splitUnion("SanitizerConfig | SanitizerPresets")
        .splitUnion("GLint | GLboolean")
        // TEMP
        .patchInterface("WebGLRenderingContextBase") {
            "$it\n    makeXRCompatible(): Promise<void>;"
        }
        // WebAssembly.Memory
        .patchVar("Memory", inNamespace = true) {
            it.replace("\n        new(descriptor: MemoryDescriptor & { shared?: false }): Memory<ArrayBuffer>;", "")
        }
        .replace("TArrayBuffer", "B")
        .patchVar("Origin") {
            it.replace(
                "\n    from(value: any): Origin;",
                "\n    from(value: OriginSource): Origin;\n    from(value: string): Origin;",
            )
        }
        .plus(
            "\n\ntype OriginSource = URL | Origin | ExtendableMessageEvent | HTMLHyperlinkElementUtils | Location | Window | WorkerGlobalScope | WorkerLocation | MessageEvent;\n",
        )
        .replace(", HTMLOrSVGElement, HTMLOrSVGOrMathMLElement", ", HTMLOrSVGOrMathMLElement")
        .replace("\ndeclare var NodeFilter: {\n", "\ndeclare namespace NodeFilter {\n")
        .replace("root: Node, whatToShow?: number,", "root: Node, whatToShow?: WhatToShow,")
        .extractUrlSource()
        // Details - https://developer.mozilla.org/en-US/docs/Web/API/Document/startViewTransition#updatecallback
        .patchInterface("ViewTransitionUpdateCallback") {
            require(it == "\n    (): any;")
            it.replace("(): any;", "(): void | PromiseLike<void>;")
        }
        .patchInterface("LockGrantedCallback<T>") {
            require(it == "\n    (lock: Lock | null): T;")
            it.replace("(lock: Lock | null): T;", "(lock: Lock | null): PromiseResult<T>;")
        }
        .patchInterface("LockManager") {
            it.replace(": Promise<Awaited<T>>;", ": Promise<T>;")
        }
        .patchInterfaces("Element", "Window") {
            it.splitToSequence("\n")
                .joinToString("\n") { line ->
                    val patchRequired = sequenceOf(
                        "scroll",
                        "scrollBy",
                        "scrollIntoView",
                        "scrollTo",
                    ).any { line.startsWith("    $it(") }

                    if (patchRequired) {
                        line.removeSuffix("): void;")
                            .also { require(it != line) }
                            .plus("): Promise<Void> ?;")
                    } else {
                        line
                    }
                }
        }
        .patchInterface("Body") {
            it + "\n" + """
            |    /**
            |     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Request/textStream)
            |     */
            |    textStream(): ReadableStream<string>;
            """.trimMargin()
        }
        .patchInterface("Blob") {
            it + "\n" + """
            |    /**
            |     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Blob/textStream)
            |     */
            |    textStream(): ReadableStream<string>;
            """.trimMargin()
        }
        .patchVar("ReadableStream") {
            it.replace(
                "from(asyncIterable: AsyncIterable<any> | Iterable<any>): ReadableStream;",
                "from<R>(source: AsyncIterable<R> | Iterable<R> | Iterable<PromiseLike<R>>): ReadableStream<R>;",
            )
        }
        .splitUnion(
            "AsyncIterable<R> | Iterable<R> | Iterable<PromiseLike<R>>",
            "AsyncIterable<R> | JsIterable<R> | JsIterable<PromiseLike<R>> | ReadonlyArray<R> | ReadonlyArray<PromiseLike<R>>",
        )
        .replace("\ntype GPUFlagsConstant = number;", "")
        .patchInterface("GPUTexture") {
            it.replace(
                "\n    readonly usage: GPUFlagsConstant;",
                "\n    readonly usage: GPUTextureUsage;",
            )
        }
        .patchInterface("GPUBuffer") {
            it.replace(
                "\n    readonly usage: GPUFlagsConstant;",
                "\n    readonly usage: GPUBufferUsage;",
            )
        }
        .applyPerformanceFixes()
        // TODO: remove after https://github.com/microsoft/TypeScript-DOM-lib-generator/pull/2606
        .patchInterfaces(
            "WebTransportDatagramDuplexStream",
            "WebTransportBidirectionalStream",
        ) {
            it.replace(
                "  readonly readable: ReadableStream;",
                "  readonly readable: ReadableStream<Uint8Array<ArrayBuffer>>;",
            )
                .replace(
                    "  readonly writable: WritableStream;",
                    "  readonly writable: WritableStream<BufferSource>;",
                )
        }
        .patchInterfaces(
            "SerialPort",
        ) {
            it.replace(
                "  readonly readable: ReadableStream | null;",
                "  readonly readable: ReadableStream<Uint8Array<ArrayBuffer>> | null;",
            )
                .replace(
                    "  readonly writable: WritableStream | null;",
                    "  readonly writable: WritableStream<BufferSource> | null;",
                )
        }
        .patchInterface(
            "WebTransport",
        ) {
            it.replace(
                "  readonly incomingBidirectionalStreams: ReadableStream;",
                "  readonly incomingBidirectionalStreams: ReadableStream<WebTransportBidirectionalStream>;",
            )
                .replace(
                    "  readonly incomingUnidirectionalStreams: ReadableStream;",
                    "  readonly incomingUnidirectionalStreams: ReadableStream<WebTransportReceiveStream>;",
                )
                .replace(
                    "  createUnidirectionalStream(options?: WebTransportSendStreamOptions): Promise<WritableStream>;",
                    "  createUnidirectionalStream(options?: WebTransportSendStreamOptions): Promise<WritableStream<BufferSource>>;",
                )
        }
        // TODO: remove after https://github.com/microsoft/TypeScript-DOM-lib-generator/issues/2612
        .plus("\ntype RTCEncodedFrame = RTCEncodedAudioFrame | RTCEncodedVideoFrame")
        .applyTransformStreamFixes()
}

private fun String.patchMimeTypes(): String =
    replace(Regex("""\b((?:mimeType|contentType)\??: )string\b"""), "$1$MIME_TYPE")
        .replace("overrideMimeType(mime: string)", "overrideMimeType(mime: $MIME_TYPE)")
        .patchVars("ImageDecoder", "MediaRecorder", "MediaSource") {
            it.replace("isTypeSupported(type: string)", "isTypeSupported(type: $MIME_TYPE)")
        }
        .patchInterfaces("ClipboardItem", "DataTransfer") {
            it.replace("types: ReadonlyArray<string>", "types: ReadonlyArray<$MIME_TYPE>")
        }
        .patchInterface("DataTransfer") {
            it.replace("format: string", "format: $MIME_TYPE")
                .replace("format?: string", "format?: $MIME_TYPE")
        }
        .patchInterface("ClipboardItem") {
            it.replace("getType(type: string)", "getType(type: $MIME_TYPE)")
        }
        .patchVar("ClipboardItem") {
            it.replace("supports(type: string)", "supports(type: $MIME_TYPE)")
        }
        .patchInterfaces(
            "Blob",
            "BlobPropertyBag",
            "DataTransferItem",
            "DataTransferItemList",
            "HTMLCanvasElement",
            "HTMLEmbedElement",
            "HTMLLinkElement",
            "HTMLMediaElement",
            "HTMLObjectElement",
            "HTMLSourceElement",
            "HyperlinkElementUtils",
            "ImageDecoder",
            "ImageDecoderInit",
            "ImageEncodeOptions",
            "MediaImage",
            "MediaSource",
            "SourceBuffer",
            "StyleSheet",
        ) {
            it.replace(Regex("""\b(type\??: )string\b"""), "$1$MIME_TYPE")
        }

private fun String.applyTransformStreamFixes(): String {
    val delimiter = "Stream extends GenericTransformStream"
    val bodies = splitToSequence(delimiter)
        .drop(1)
        .map { it.substringBefore("\n}\n") }
        .toList()

    var result = this

    for (oldBody in bodies) {
        val input = oldBody
            .substringAfter("readonly writable: WritableStream<", "")
            .substringBefore(">;", "")

        val output = oldBody
            .substringAfter("readonly readable: ReadableStream<", "")
            .substringBefore(">;", "")

        val newBody = "<$input, $output> $oldBody"

        result = result.replaceFirst(oldBody, newBody)
    }

    return result
        .replace(
            "interface GenericTransformStream {",
            "interface GenericTransformStream<I = any, O = any> extends TransformStreamLike<I, O> {",
        )
        .patchInterface("GenericTransformStream") {
            it.replace(
                "  readonly readable: ReadableStream;",
                "  readonly readable: ReadableStream<O>;",
            )
                .replace(
                    "  readonly writable: WritableStream;",
                    "  readonly writable: WritableStream<I>;",
                )
        }
        .replace(
            "(transform: ReadableWritablePair<T, R>,",
            "(transform: TransformStreamLike<R, T>,",
        )
        .replace(
            "interface ReadableWritablePair<R = any, W = any>",
            "interface TransformStreamLike<I = any, O = any>",
        )
        .patchInterface("TransformStreamLike") {
            it.replace(
                "  readable: ReadableStream<R>;",
                "  readonly readable: ReadableStream<O>;",
            )
                .replace(
                    "  writable: WritableStream<W>;",
                    "  readonly writable: WritableStream<I>;",
                )
        }
        .replace(
            "interface TransformStream<I = any, O = any> {",
            "interface TransformStream<I = any, O = any> extends TransformStreamLike<I, O> {",
        )
        .patchInterface("XPathEvaluatorBase") {
            it.replace(
                ", type?: number, result?: XPathResult",
                ", type?: XPathResult.ResultType, result?: XPathResult",
            )
        }
}

private fun String.applyPerformanceFixes(): String =
    replace(
        """
    getEntriesByName(name: string, type: "mark"): PerformanceMark[];
    getEntriesByName(name: string, type: "measure"): PerformanceMeasure[];
    getEntriesByName(name: string, type: "resource"): PerformanceResourceTiming[];
    """.trimEnd(),
        "",
    )
        .replace(
            """
    getEntriesByType(type: "mark"): PerformanceMark[];
    getEntriesByType(type: "measure"): PerformanceMeasure[];
    getEntriesByType(type: "resource"): PerformanceResourceTiming[];
    """.trimEnd(),
            "",
        )
        .replace(
            "getEntriesByName(name: string, type?: string): PerformanceEntryList;",
            "getEntriesByName(name: string): PerformanceEntryList;\n" +
                    "    getEntriesByName<T extends PerformanceEntry>(name: string, type: PerformanceEntryType<T>): T[];",
        )
        .replace(
            "    getEntriesByType(type: string): PerformanceEntryList;",
            "    getEntriesByType<T extends PerformanceEntry>(type: PerformanceEntryType<T>): T[];",
        )
        .replace(
            "    readonly supportedEntryTypes: ReadonlyArray<string>;",
            "    readonly supportedEntryTypes: ReadonlyArray<PerformanceEntryType<*>>;",
        )
        .patchInterface("PerformanceEntry") {
            it.replace(
                "    readonly entryType: string;",
                "    readonly entryType: PerformanceEntryType<*>;",
            )
        }
        .patchInterface("PerformanceObserverInit") {
            it.replace(
                "    entryTypes?: string[];",
                "    entryTypes?: ReadonlyArray<PerformanceEntryType<*>>;",
            ).replace(
                "    type?: string;",
                "    type?: PerformanceEntryType<*>;",
            )
        }
        .patchInterface("CSSStyleDeclarationBase") {
            it.replace(
                "\n    getPropertyPriority(property: string): string;",
                "\n    getPropertyPriority(property: PropertyName<*>): string;" +
                        "\n    getPropertyPriority(property: string): string;",
            )
                .replace(
                    "\n    getPropertyValue(property: string): string;",
                    "\n    getPropertyValue<T extends JsAny>(property: PropertyName<T>): T;" +
                            "\n    getPropertyValue(property: string): string;",
                )
                .replace(
                    "\n    removeProperty(property: string): string;",
                    "\n    removeProperty<T extends JsAny>(property: PropertyName<T>): T;" +
                            "\n    removeProperty(property: string): string;",
                )
                .replace(
                    "\n    setProperty(property: string, value: string | null, priority?: string): void;",
                    "\n    setProperty<T extends JsAny>(property: PropertyName<T>, value: T | null, priority?: string): void;" +
                            "\n    setProperty(property: string, value: string | null, priority?: string): void;",
                )
        }
        // preparing for renaming `GPUCanvasToneMapping` -> `CanvasToneMapping`
        // https://github.com/w3c/webref/commit/7e2fb086cc39a31d00e2c445a7091768644c70dc
        .let {
            it.replace("GPUCanvasToneMapping", "CanvasToneMapping")
                .also { result -> require(result != it) { "`GPUCanvasToneMapping` isn't detected!" } }
        }

internal val DOM_GEOMETRY_ALIASES = listOf(
    "DOMQuadInit" to "DOMQuad",
    "DOMPointInit" to "DOMPointReadOnly",
    "DOMRectInit" to "DOMRectReadOnly",
    "DOMMatrixInit" to "DOMMatrixReadOnly",
    "DOMMatrix2DInit" to "DOMMatrixReadOnly",
)

private fun String.extractUrlLike(): String =
    patchVar("URL") {
        it.replace(": string | URL,", ": string | URLLike,")
            .replace(": string | URL)", ": string | URLLike)")
    }
        .patchInterface("XMLHttpRequest") {
            it.replace(": string | URL,", ": string | URLLike,")
                .replace(": string | URL)", ": string | URLLike)")
        }
        .plus("\n")
        .plus("type URLLike = URL | Location | WorkerLocation;")
        .plus("\n")

private fun String.extractUrlSource(): String {
    val value = substringAfter("createObjectURL(obj: ")
        .substringBefore(")")

    return patchVar("URL") {
        it.replace("createObjectURL(obj: $value)", "createObjectURL(obj: URLSource)")
    } + "\n" +
            "type URLSource = $value;" +
            "\n"
}

private fun String.patchDomGeometry(): String =
    DOM_GEOMETRY_ALIASES.fold(this) { acc, (initType, aliasType) ->
        val aliasComment = if ("2D" in initType) " /* $initType */" else ""
        acc.splitUnionSafety(initType, aliasType + aliasComment)
    }
        .replace(": DOMRectInit", ": DOMRectReadOnly")

private fun String.patchVideoFrameCallback(): String =
    replace(
        "cancelVideoFrameCallback(handle: number): void;",
        "cancelVideoFrameCallback(requestId: $VIDEO_FRAME_REQUEST_ID): void;",
    )
        .replace(
            "requestVideoFrameCallback(callback: VideoFrameRequestCallback): number;",
            "requestVideoFrameCallback(callback: VideoFrameRequestCallback): $VIDEO_FRAME_REQUEST_ID;",
        )

internal fun String.addStrictPostMessageSupport(): String =
    splitToSequence("\n")
        .flatMap { line ->
            if (line.startsWith("    postMessage(message: any")) {
                sequenceOf(
                    line,
                    line.replaceFirst(": any", ": string"),
                )
            } else {
                sequenceOf(line)
            }
        }
        .joinToString("\n")

private fun String.patchCollections(): String {
    var result = this

    sequenceOf(
        "NodeList" to "Node",
        "HTMLCollectionBase" to "Element",
        "HTMLCollection" to "Element",
    ).forEach { (type, bound) ->
        val body = Regex("""interface $type [\s\S]+?}""")
            .find(this)!!
            .value

        val newBody = body
            .replaceFirst(type, "$type<T extends $bound>")
            .replace(": $bound", ": T")

        result = result.replace(body, newBody)
    }

    return result
}

internal fun String.patchInterfaces(
    vararg names: String,
    transform: (String) -> String,
): String =
    names.fold(this) { acc, name ->
        acc.patchInterface(name, transform = transform)
    }

internal fun String.patchInterface(
    name: String,
    inNamespace: Boolean = false,
    transform: (String) -> String,
): String {
    val space = if (inNamespace) "    " else ""
    val declarationStart = sequenceOf(
        "\n${space}interface $name ",
        "\n${space}interface $name<",
    ).firstOrNull { it in this }
        ?: return this

    val oldBody = "\n" + substringAfter(declarationStart, "")
        .substringAfter("{\n", "")
        .substringBefore("\n${space}}", "")

    return replaceFirst(oldBody, transform(oldBody))
}

internal fun String.patchVars(
    vararg names: String,
    transform: (String) -> String,
): String =
    names.fold(this) { acc, name ->
        acc.patchVar(name, transform = transform)
    }

internal fun String.patchVar(
    name: String,
    inNamespace: Boolean = false,
    transform: (String) -> String,
): String {
    val prefix = if (inNamespace) "    " else "declare "
    val declarationStart = "${prefix}var $name: {\n"
    val declarationEnd = if (inNamespace) "\n    };" else "\n};"
    val oldBody = substringAfter(declarationStart, "")
        .substringBefore(declarationEnd, "")
        .ifEmpty { return this }

    return replaceFirst(declarationStart + oldBody, declarationStart + transform(oldBody))
}

private fun String.patchQuerySelectors(): String =
    this
        .replace(
            "querySelector<K extends keyof HTMLElementTagNameMap>(selectors: K): HTMLElementTagNameMap[K] | null;",
            "querySelector<T extends Element>(selectors: TagName<T>): T | null;",
        )
        .replace(
            "querySelector<K extends keyof SVGElementTagNameMap>(selectors: K): SVGElementTagNameMap[K] | null;",
            "",
        )
        .replace(
            "querySelector<K extends keyof MathMLElementTagNameMap>(selectors: K): MathMLElementTagNameMap[K] | null;",
            "",
        )
        .replace(
            "querySelector<E extends Element = Element>(selectors: string): E | null;",
            "querySelector(selectors: string): Element | null;",
        )
        .replace(
            "querySelectorAll<K extends keyof HTMLElementTagNameMap>(selectors: K): NodeList<HTMLElementTagNameMap[K]>;",
            "querySelectorAll<T extends Element>(selectors: TagName<T>): NodeList<T>;",
        )
        .replace(
            "querySelectorAll<K extends keyof SVGElementTagNameMap>(selectors: K): NodeList<SVGElementTagNameMap[K]>;",
            "",
        )
        .replace(
            "querySelectorAll<K extends keyof MathMLElementTagNameMap>(selectors: K): NodeList<MathMLElementTagNameMap[K]>;",
            "",
        )
        .replace(
            "querySelectorAll<E extends Element = Element>(selectors: string): NodeList<E>;",
            "querySelectorAll(selectors: string): NodeList<Element>;",
        )
        .replace(
            "\"$XHTML_NAMESPACE\"",
            "XHTML_NAMESPACE",
        )
        .replace(
            "\"$SVG_NAMESPACE\"",
            "SVG_NAMESPACE",
        )
        .replace(
            "\"$MATHML_NAMESPACE\"",
            "MATHML_NAMESPACE",
        )
        .replace(
            "type ReadableStreamReadResult<T> = ReadableStreamReadValueResult<T> | ReadableStreamReadDoneResult<T>;\n",
            "",
        )
        .replace(
            "\ninterface ReadableStreamReadValueResult<T> {",
            "\ninterface ReadableStreamReadResult<T> {",
        )
        .patchInterface("ReadableStreamReadResult") {
            it.replace("done: false;", "done: boolean;")
                .replace("value: T;", "value: T | undefined;")
        }
        .replace(
            "\ninterface Worklet {",
            "\ninterface Worklet<M extends WorkletModule> {",
        )
        .patchInterface("Worklet") {
            val addModule = it.splitToSequence("\n")
                .first { it.startsWith("    addModule(moduleURL: string | URL, ") }

            it + "\n" + addModule.replaceFirst("URL: string | URL", ": M")
        }
        .replace(
            "\ninterface AudioWorklet extends Worklet {",
            "\ninterface AudioWorklet extends Worklet<AudioWorkletModule> {",
        )
        .patchInterface("ServiceWorkerContainer") {
            val register = it.splitToSequence("\n")
                .first { it.startsWith("    register(scriptURL: string | URL, ") }

            it + "\n" + register.replaceFirst("scriptURL: string | URL", "module: ServiceWorkerModule")
        }
        .patchInterface("WebSocket") {
            it.replace(
                "    readonly readyState: 0 | 1 | 2 | 3;",
                "    readonly readyState: ReadyState;",
            )
        }
        .patchInterface("FileReader") {
            it.replace(
                "    readonly readyState: 0 | 1 | 2;",
                "    readonly readyState: ReadyState;",
            )
        }
        .replace(
            "(workerOrWorkerAndParameters: Worker,",
            "(worker: Worker,",
        )

private fun String.patchDecodeAudioData(): String =
    patchInterface("BaseAudioContext") {
        it.replace(
            "decodeAudioData(audioData: ArrayBuffer, successCallback?: DecodeSuccessCallback | null, errorCallback?: DecodeErrorCallback | null): Promise<AudioBuffer>;",
            "decodeAudioData(audioData: ArrayBuffer): Promise<AudioBuffer>;",
        )
    }

private val CONST_RE = Regex("""\s+readonly [A-Z_]+: [\dA-Zx]+;""")

private fun String.removeDuplicatedInstanceConstants(): String =
    splitToSequence("\ndeclare var ")
        .drop(1)
        .map { it.substringBefore("\n};") }
        .flatMap { source ->
            val name = source.substringBefore(": {")
            if (name.startsWith("WebGL"))
                return@flatMap emptySequence()

            val lines = source.substringAfter(": {").split("\n")
            lines.asSequence()
                .mapIndexedNotNull { index, line ->
                    if (CONST_RE.matches(line)) {
                        val previousLine = lines.getOrNull(index - 1) ?: ""
                        if (previousLine.startsWith("    /** ")) {
                            previousLine + "\n" + line
                        } else line
                    } else null
                }
                .map { name to it }
        }
        .fold(this) { result, (name, constant) ->
            result.patchInterface(name) {
                it.replace("\n$constant", "")
            }
        }

private fun String.applyEnumPatches(): String {
    val names = splitToSequence("\n")
        .mapNotNull { line ->
            line.removeSurrounding("type ", "Flags = number;")
                .takeIf { it != line }
        }
        .toList()

    var result = this
    for (name in names) {
        result = result
            .replace("\ntype ${name}Flags = number;", "")
            .replace("${name}Flags", name)
    }

    return result
}

private fun String.applyInlineUnionPatches(): String =
    UNION_DATA_LIST.fold(this) { acc, data ->
        val values = data.values.let {
            if (data.name == PRELOAD) it + "" else it
        }

        val before = ": " + values.joinToString(" | ") { "\"$it\"" }
        require(before in acc)
        acc.replace(before, ": ${data.name}")
    }

// TODO: remove after `splitUnion` fix
private fun String.splitUnionSafety(
    union: String,
    unionBody: String,
): String {
    val parts = unionBody.split(" | ")

    return splitToSequence("\n")
        .flatMap { line ->
            splitUnionLine(
                line = line,
                union = union,
                parts = parts,
                optional = true,
            )
        }
        .joinToString("\n")
}

internal fun String.splitTypealias(
    name: String,
    safeMode: Boolean = false,
): String {
    val aliasDeclaration = "\ntype $name = "
    val aliasBody = substringAfter(aliasDeclaration)
        .substringBefore("\n")

    val replacement = aliasBody.removeSuffix(";")

    if (safeMode) {
        return splitUnion(name, replacement)
    }

    return replace(aliasDeclaration + aliasBody, "")
        .replace(name, replacement)
}

internal fun String.splitUnion(
    union: String,
    unionBody: String? = null,
): String {
    val parts = (unionBody ?: union).split(" | ")

    return sequence {
        var comment = ""

        for (sourceLine in splitToSequence("\n")) {
            val isComment = sourceLine.trimStart().let {
                it.startsWith("/*") || it.startsWith("*")
            }

            if (isComment) {
                comment += sourceLine + "\n"
                continue
            }

            sequenceOf(sourceLine)
                .flatMap { line ->
                    splitUnionLine(
                        line = line,
                        union = union,
                        parts = parts,
                        optional = true,
                    )
                }
                .flatMap { line ->
                    splitUnionLine(
                        line = line,
                        union = union,
                        parts = parts,
                        optional = false,
                    )
                }
                .forEach { yield(comment + it) }

            comment = ""
        }
    }.joinToString("\n")
}

private fun splitUnionLine(
    line: String,
    union: String,
    parts: List<String>,
    optional: Boolean,
): Sequence<String> {
    if ("(" !in line || (line.indexOf(":") < line.indexOf("(")))
        return sequenceOf(line)

    val optionality = if (optional) "?" else ""
    val declaration = "$optionality: $union"

    if (declaration !in line)
        return sequenceOf(line)

    return parts.asSequence()
        .mapIndexed { index, part ->
            line.replace(declaration, if (index == 0) "$optionality: $part" else ": $part")
        }
}
